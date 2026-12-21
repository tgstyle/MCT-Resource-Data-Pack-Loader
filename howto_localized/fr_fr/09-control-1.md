[Sommaire](../../HOWTO.md#français) · [← Précédent](08-game-modes.md) · [Suivant →](09-control-2.md)

# Contrôle

## Scripts

Un script s'exécute lorsqu'un JSON du pack le nomme, avec `scriptFile` (un fichier `.js` du pack) ou `script` (du JavaScript écrit directement dans le JSON). Un fichier `.js` qu'aucun JSON ne nomme ne s'exécute jamais.

Les scripts sont du JavaScript ES6. RDPL les exécute en mode interprété avec le moteur Rhino intégré au mod.

Cette section commence par un exemple de script qui fonctionne, puis donne la référence : les événements, l'objet `rdpl`, les valeurs que reçoit un script, le JavaScript qui fonctionne et l'endroit où vont les erreurs.

### Activer les scripts

Un pack qui contient un fichier `scripts/events/*.json` avec une entrée valide exécute ses scripts dès que le pack se charge, et `/rdplserver reload` les charge à nouveau.

Aucun fichier de configuration du jeu ne désactive les scripts d'événement, les scripts d'objet ou `rdpl`, et le journal ne contient aucune ligne indiquant qu'un script a été ignoré parce que les scripts sont désactivés.

Les scripts de registre font exception. Ils s'exécutent pendant le chargement du jeu, ils ont donc besoin que la catégorie `content` ait `load` activé (la valeur par défaut) et `vanillaClients` désactivé (la valeur par défaut). Avec l'un ou l'autre modifié, les scripts de registre ne s'exécutent jamais, et aucune ligne ne le signale. Avec `load` activé et `vanillaClients` désactivé, une entrée dont aucun mod ne fournit le registre est journalisée sous la forme `no mod provides the registry '<name>', ignoring it`.

Un script installé qui ne fait rien n'est donc jamais désactivé : vérifiez plutôt le JSON du pack et le journal (voir [Où vont les erreurs](#où-vont-les-erreurs)).

### Votre premier script

Ce pack indique ce que contenait un coffre. Quand un joueur casse un coffre, la barre d'action indique combien de lingots d'or il contenait. Le pack est un zip dans `rdploader/`, avec cette disposition :

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` est le fichier habituel :

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` nomme l'événement, le filtre sur les coffres et pointe vers le fichier de script :

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`data/shrine/scripts/chest_broken.js` :

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

Le script reçoit `pos` (la position du bloc cassé) et `rdpl`, car `block_break` les fournit, comme le liste le tableau des types d'événements. `rdpl.world.scanAt` compte les lingots d'or dans le conteneur à cette position, et `rdpl.actionbar` affiche un texte au joueur qui a cassé le bloc.

Pour l'essayer :

1. Placez le zip dans `rdploader/` puis lancez un monde, ou exécutez `/rdplserver reload` dans un monde déjà ouvert.
2. Placez un coffre, mettez-y quelques lingots d'or, puis cassez-le.
3. La barre d'action affiche `Chest held 3 gold ingots, item handler: true`, avec votre compte.

Si rien ne se passe, ouvrez `logs/rdpl.log` dans le dossier du jeu. Une entrée contenant une faute de frappe dans une clé, un événement inconnu, ou un `scriptFile` qui ne commence pas par `scripts/` et ne se termine pas par `.js` y est journalisée avec le nom du fichier, et l'entrée est ignorée. Un script qui échoue est journalisé sous la forme `Script shrine:scripts/chest_broken.js failed: ...`, avec le numéro de ligne.

### Autres exemples

Tous ces exemples se trouvent dans le pack RDPLExampleScripts, sous `data/shrine/`, sauf les deux derniers.

Un `script` inline garde un script court dans le JSON, sans fichier `.js`. La dernière valeur du script décide : si elle vaut le texte `'cancel'`, l'événement est annulé. Cette entrée refuse un coup porté à un mouton quand le joueur tient un bâton, et met le bâton en recharge pendant deux secondes :

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Chaque exécution démarre avec des variables neuves, donc un script qui doit retenir quelque chose le sauvegarde avec `rdpl.data()`. `scripts/login.js`, lancé par une entrée `player_login`, compte les visites d'un joueur :

```json
{
  "event": "player_login",
  "scriptFile": "scripts/login.js"
}
```

```js
rdpl.runCommand("scoreboard objectives add shrine dummy");
var seen = rdpl.data(rdpl.player);
var visits = (seen.has("visits") ? seen.get("visits") : 0) + 1;
seen.set("visits", visits);
rdpl.actionbar("Shrine pack: visit " + visits + (rdpl.hasStage("shrine_blessed") ? ", blessed" : ", not blessed"));
```

`rdpl.memory()` est l'autre endroit où garder quelque chose entre deux exécutions, et le seul où les scripts se partagent des données. Il renvoie une seule table pour tout le serveur, que chaque script lit et écrit avec `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` et `keys()`. Contrairement à `rdpl.data()`, elle garde n'importe quelle valeur telle quelle, une fonction comprise, si bien qu'un script peut stocker une fonction d'aide et qu'un autre l'appelle. Elle n'est jamais sauvegardée : `/rdplserver reload` et l'arrêt du serveur la vident, donc un script qui trouve une clé absente la remet.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
```

Un pack qui veut seulement remettre des objets à un joueur en se connectant n'a pas besoin d'entrée d'événement. Un fichier placé dans `starting_items/` donne ses objets quand un joueur se connecte :

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Clé     | Type    | Défaut | Rôle                                                                                                                                                      |
| ------- | ------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `items` | liste   | aucun  | Les piles à donner. Chaque entrée a un `item` (comme `minecraft:bread`, avec des données en plus comme ailleurs) et un `count` d'au moins 1, 1 par défaut |
| `once`  | booléen | `true` | `true` : chaque joueur reçoit les objets à sa première connexion après l'apparition du fichier, et jamais plus. `false` : chaque connexion les donne      |

Le drapeau `once` est gardé pour chaque joueur, sous le nom du pack et du fichier, donc un fichier ajouté plus tard donne ses objets aux joueurs déjà venus. Ce qui ne tient pas dans l'inventaire tombe aux pieds du joueur. Une entrée sans objet, ou avec un objet inconnu, est signalée dans le journal avec le nom du fichier et l'entrée, puis ignorée.

`rdpl.schedule` exécute une fonction plus tard. `scripts/altar_placed.js` s'exécute quand un joueur pose un bloc d'or dans l'Overworld ; il utilise les données du monde, celles du joueur et celles d'une équipe, fait apparaître un mouton, et affiche un second message dans la barre d'action cinq secondes plus tard :

```json
{
  "event": "block_place",
  "filter": { "dimension": "minecraft:overworld", "block": "minecraft:gold_block" },
  "scriptFile": "scripts/altar_placed.js"
}
```

```js
if (rdpl.player) {
  var store = rdpl.data();
  var altars = (store.has("altars") ? store.get("altars") : 0) + 1;
  store.set("altars", altars);
  rdpl.data(rdpl.player).set("last_altar", pos.getX() + "," + pos.getY() + "," + pos.getZ());
  rdpl.teamData("shrine").set("founded", true);
  rdpl.addStage("shrine_builder");
  rdpl.world.summon("minecraft:sheep", pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, "{Color:11b}");
  rdpl.world.placeStructure("minecraft:igloo/top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

Un script `loot_drop` modifie ce qu'un mob laisse tomber grâce à `drops`. Celui-ci retire la chair putréfiée des objets lâchés par un zombie et ajoute une émeraude :

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (drops.stack(i).getItem().getDescriptionId() === "item.minecraft.rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

Un script `loot_roll` agit sur le résultat de n'importe quelle table de butin, et pas seulement sur celle d'un mob. Celui-ci ajoute une émeraude à chaque tirage de la table de coffre du pack, `data/shrine/loot_tables/chests/vault.json`, depuis le script `data/shrine/scripts/vault_roll.js` :

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "scriptFile": "scripts/vault_roll.js"
}
```

```js
drops.add("minecraft:emerald", 1);
```

La boucle compte à rebours, afin que retirer une pile ne décale pas celles qui restent à vérifier.

Un script de registre ajoute un objet pendant le chargement du jeu. Son entrée se trouve dans `scripts/registries/`, et non dans `scripts/events/` :

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("shrine:script_food", new Item(new Properties().food(food)));
```

Le nom doit se trouver dans l'espace de noms du pack, ici `shrine`. L'objet a toujours besoin d'un modèle, d'une texture et d'une entrée de langue pour apparaître correctement en jeu.

### Le JavaScript qui fonctionne

Le moteur est Rhino, réglé sur le niveau de langage ES6, en mode interprété. Ces éléments fonctionnent :

- `var`, `let` et `const`, avec `let` et `const` limités à leur bloc
- les fonctions fléchées, les paramètres par défaut, et la syntaxe `...` de propagation et de reste
- les chaînes de gabarit, comme `` `Visit ${visits}` ``
- la déstructuration de tableaux et d'objets, dans les déclarations et dans les paramètres
- `for...of`, les générateurs avec `function*`, et `Symbol`
- `Map`, `Set`, `WeakMap` et `WeakSet`
- `JSON.parse` et `JSON.stringify`, et `Math`, y compris l'opérateur `**`
- `??`, `??=` et `?.`
- les méthodes de chaînes comme `includes`, `startsWith`, `repeat` et `at`, les méthodes de tableaux comme `includes`, `at` et `flatMap`, ainsi que `Object.assign` et `Object.fromEntries`

Ces éléments ne fonctionnent pas :

- `class`. C'est un mot réservé que l'analyseur rejette : un script qui l'utilise ne se compile pas. Utilisez une fonction et un objet à la place.
- `async` et `await`, ainsi que `import` et `export`.
- `Packages` dans n'importe quel script. Utilisez `java(className)` à la place (voir [Ce qu'un script peut atteindre](#ce-quun-script-peut-atteindre)).
- Les noms de navigateur ou de Node comme `console`, `setTimeout` et `require`. Ils n'existent pas dans un script. Utilisez `rdpl.schedule` pour attendre à la place de `setTimeout`.

Chaque exécution démarre avec un jeu de variables neuf : un `var` défini dans une exécution disparaît dans la suivante. Gardez ce qui doit durer dans `rdpl.data()`.

Une exécution s'arrête après environ 50 ms (voir [Limites](#limites)). Une pile d'appels de plus de 200 niveaux échoue.

### Les valeurs que reçoit un script

Chaque événement remet à un script ses propres valeurs (voir le tableau des types d'événements). Ce sont les objets du jeu eux-mêmes : un script appelle donc les noms de méthodes Mojang du jeu, comme `pos.getX()` et `player.getScoreboardName()`. RDPL associe les noms lisibles aux membres obfusqués du jeu.

Les tableaux ci-dessous listent les méthodes courantes, mais toute méthode qui a un nom Mojang fonctionne. L'exception est une méthode qui prend en argument un type du jeu, comme un `DamageSource` : un script d'événement ne peut pas l'appeler, car il ne peut pas en construire un.

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (une position de bloc) :

| Membre                                   | Ce qu'il donne                              |
| ---------------------------------------- | ------------------------------------------- |
| `getX()`, `getY()`, `getZ()`             | Les coordonnées, sous forme de nombres      |
| `above()`, `below()`                     | La position du bloc au-dessus ou en dessous |
| `north()`, `south()`, `east()`, `west()` | La position d'un bloc dans cette direction  |
| `offset(x, y, z)`                        | La position déplacée de cette valeur        |

`state` (un état de bloc) :

| Membre                          | Ce qu'il donne                                                                  |
| ------------------------------- | ------------------------------------------------------------------------------- |
| `getBlock()`                    | Le bloc                                                                         |
| `String(state.getBlock())`      | L'id du bloc à l'intérieur de `Block{...}`, comme `Block{minecraft:gold_block}` |
| `getBlock().getDescriptionId()` | La clé de traduction du bloc, comme `block.minecraft.gold_block`                |
| `isAir()`                       | Vrai pour un bloc d'air                                                         |

`entity` et `player` (un joueur est une entité avec davantage de membres) :

| Membre                                          | Ce qu'il donne                                                                            |
| ----------------------------------------------- | ----------------------------------------------------------------------------------------- |
| `getName()`                                     | Le nom sous forme de composant de texte ; appelez `getString()` dessus pour du texte brut |
| `getScoreboardName()`                           | Le nom d'un joueur en texte brut, celui qu'utilisent les tableaux des scores              |
| `getId()`, `getUUID()`                          | L'id numérique, et l'UUID (appelez `toString()` dessus)                                   |
| `blockPosition()`                               | La position du bloc qu'il occupe                                                          |
| `getX()`, `getY()`, `getZ()`                    | Sa position exacte, sous forme de nombres                                                 |
| `isRemoved()`                                   | Vrai quand il a été retiré                                                                |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | Son état                                                                                  |
| `getHealth()`, `getMaxHealth()`                 | La vie d'une entité vivante, d'un mob ou d'un joueur                                      |
| `setHealth(value)`                              | Fixe la vie d'une entité vivante                                                          |
| `getMainHandItem()`                             | La pile d'objets dans sa main principale                                                  |
| `level()`                                       | Le monde dans lequel il se trouve                                                         |
| `getDisplayName()`                              | Le nom tel qu'il s'affiche dans le chat, sous forme de composant de texte                 |
| `getFoodData().getFoodLevel()` (joueur)         | La valeur de faim du joueur                                                               |
| `isCreative()` (joueur)                         | Vrai en mode créatif                                                                      |
| `giveExperienceLevels(n)` (joueur)              | Donne des niveaux                                                                         |
| `getTags()`                                     | Les tags de l'entité, y compris ceux que `addStage` pose sur un joueur                    |

Une pile d'objets, comme `player.getMainHandItem()` ou `drops.stack(0)`, possède ces méthodes :

- `getCount()` donne le nombre d'objets de la pile.
- `isEmpty()` est vrai quand la pile ne contient aucun objet.
- `getItem().getDescriptionId()` donne la clé de traduction de l'objet, comme `item.minecraft.rotten_flesh`.
- `getHoverName()` donne le nom de la pile sous forme de composant de texte.

Valeurs simples :

| Nom          | Dans les événements                 | Ce que c'est                                                                                                                     |
| ------------ | ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`          | L'entité qui a infligé les dégâts, ou `null` pour une chute, un feu et autres dégâts similaires. Vérifiez-la avant de l'utiliser |
| `damageType` | `entity_hurt`, `loot_drop`          | Texte, l'id du message du type de dégât, comme `player`, `mob`, `fall`, `lava` ou `drown`                                        |
| `amount`     | `entity_hurt`                       | Les dégâts, sous forme de nombre                                                                                                 |
| `from`, `to` | `dimension_change`, `entity_travel` | Noms de dimensions, comme `minecraft:overworld` et `minecraft:the_nether`                                                        |
| `tick`       | `server_tick`, `entity_tick`        | Le temps de jeu : celui de l'Overworld pour `server_tick`                                                                        |
| `event`      | `mod_event`                         | L'objet d'événement de la classe nommée dans `class` ; ses méthodes lisibles fonctionnent                                        |
| `drops`      | `loot_drop`, `loot_roll`            | La liste des objets lâchés, voir sous le tableau des types d'événements                                                          |
| `dimension`  | `entity_tick`                       | L'identifiant de la dimension où se trouve l'entité, comme `minecraft:overworld`                                                 |
| `shooter`    | `projectile_hit`                    | L'entité qui a tiré le projectile, ou `null` quand il n'en a pas                                                                 |
| `target`     | `projectile_hit`                    | L'entité que le projectile a touchée, ou `null` quand il a touché un bloc                                                        |
| `hit`        | `projectile_hit`                    | `"entity"` ou `"block"`, ce que le projectile a touché                                                                           |
| `table`      | `loot_roll`                         | L'id de la table de butin qui a été lancée, comme `minecraft:chests/simple_dungeon`                                              |
| `targetType` | `loot_roll`                         | À quoi sert la table, pris au début de son chemin, voir plus bas                                                                 |

`rdpl.level` est le monde serveur. `rdpl.level.getBlockState(pos)` donne un état de bloc, et `rdpl.level.getGameTime()` donne le temps de jeu.

### Où vont les erreurs

Chaque message de script va dans `logs/rdpl.log`, dans le dossier du jeu. Un script qui échoue ne fait jamais planter le jeu et n'arrête jamais les autres scripts. Une ligne du journal nomme un fichier de script sous la forme `<namespace>:<path>`, comme `shrine:scripts/chest_broken.js`, et un script inline sous la forme `<entry file id>#<number>`.

| Cas                                                   | Ligne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Fichier nommé mais absent                             | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| Erreur de compilation (une faute de frappe, `class`)  | `Script <name> did not compile: <message>`, et le script est ignoré jusqu'au prochain rechargement                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| Erreur d'exécution                                    | `Script <name> failed: <message>`, puis la pile du script avec les numéros de ligne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| Au-delà de la limite de temps                         | `Script <name> took longer than 50 ms, stopped`, avec 50 ms sauf si `timeLimitMs` indique autre chose                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| Désactivé                                             | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, écrit quand un script échoue ou dépasse la limite de temps trois fois de suite. Une exécution réussie remet le compte à zéro. `<side>` vaut `server` ou `client`. Côté serveur, le réglage `disableOnError` indique quels types font cela : vide signifie tous les types sauf `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` et `player_login`. Un script client le fait toujours, et se contente d'être consigné |
| Classe Java introuvable                               | `Script <name> failed: The class <name> was not found`, quand `java(className)` nomme une classe qui n'existe pas                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Classe inutilisable de ce côté                        | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, quand la classe a besoin d'une autre classe qu'un serveur dédié n'a pas                                                                                                                                                                                                                                                                                                                                                                                              |
| Pas une interface                                     | `Script <name> failed: rdpl.implement: <interface> is not an interface`, quand `rdpl.implement` nomme une classe qui n'est pas une interface                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Interface introuvable                                 | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, quand `rdpl.implement` nomme une classe qui n'existe pas                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| Méthode implémentée sans fonction                     | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, quand un appel atteint une méthode absente de la table et que l'interface n'a pas de valeur par défaut pour elle                                                                                                                                                                                                                                                                                                                                         |
| Méthode implémentée hors du thread serveur            | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, et l'appel renvoie la valeur zéro                                                                                                                                                                                                                                                                                                                                                                                                                             |
| Méthode implémentée renvoyant le mauvais type         | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, et l'appel renvoie la valeur zéro                                                                                                                                                                                                                                                                                                                                                                                                                                |
| Une fonction planifiée échoue                         | `Script scheduled function took longer than 50 ms, stopped`, ou `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Un script `when` échoue ou dépasse la limite de temps | `Entry <id> is held back: its when script <name> failed` pour les règles de recette, ou `The when script <name> failed, so the entry it gates is held back` pour les cartes, zones et événements. L'entrée est ignorée et le reste du pack s'exécute                                                                                                                                                                                                                                                                                                                            |
| L'entrée ne se charge pas                             | `<file id>: <reason>, ignoring it`, avec les raisons listées sous les tableaux des événements et des registres                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| Trop de fonctions planifiées                          | `Script scheduler: too many scheduled script functions, dropped`, une seule fois ; ensuite `rdpl.schedule` écarte les fonctions suivantes sans ligne, jusqu'au rechargement                                                                                                                                                                                                                                                                                                                                                                                                     |
| Un script a trop de fonctions planifiées              | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, consigné une fois par script jusqu'à ce que la file se vide. `N` est `maxScheduledPerScript`, et les suivantes sont écartées sans ligne de journal                                                                                                                                                                                                                                                                                                                                                 |
| Dépassement du budget de tick                         | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, consigné une fois par tick. `N` est `tickBudgetMs`. Une exécution de script qui commencerait après est sautée jusqu'au tick suivant, et les fonctions planifiées échues attendent dans la file                                                                                                                                                                                                                                                                                                  |
| Au-delà de `errorLogLimit`                            | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, une fois par script, à la première erreur après `N`. `N` est `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                                                      |

Un script qui n'a pas compilé reste en échec jusqu'à `/rdplserver reload` : corrigez le fichier, puis rechargez.

Utiliser `Packages` dans un script n'est pas un refus : le nom n'existe tout simplement pas, et le journal affiche `Script <name> failed:` suivi d'une erreur de référence pour lui.

### Événements de script

`data/<namespace>/scripts/events/*.json`

Le nom du fichier est à votre choix. RDPL lit chaque fichier JSON du dossier, et les entrées de plusieurs fichiers s'appliquent toutes. Chaque fichier est une entrée : l'événement à écouter, un filtre facultatif, et le script à exécuter quand l'événement se produit.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
}
```

```json
{
  "event": "item_use",
  "filter": { "item": "minecraft:clock" },
  "when": { "advancement": "mypack:timekeeper", "dimension": "minecraft:overworld" },
  "runs": "mypack:clock/tell_time",
  "cancel": true,
  "deny": "You do not know how to read this yet"
}
```

| Clé          | Requis                | Valeur              | Défaut                                         | Rôle                                                                                                                                                                                                                                                                                                                     |
| ------------ | --------------------- | ------------------- | ---------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | non                   | liste de chaînes    | aucun                                          | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                                                 |
| `event`      | oui                   | un type d'événement | aucun                                          | L'événement à écouter, dans le tableau ci-dessous                                                                                                                                                                                                                                                                        |
| `every`      | non                   | entier, ticks       | `1` ; `20` pour `player_tick` et `server_tick` | Ne s'exécute que sur les ticks où l'heure du monde est un multiple de cette valeur. Vérifié avant que le script ne s'exécute. En dessous de 1, c'est signalé et l'entrée est ignorée                                                                                                                                     |
| `filter`     | non                   | objet               | tous                                           | Restreint l'événement aux cas qui correspondent. Vérifié avant que le script ne s'exécute, voir les clés de filtre ci-dessous                                                                                                                                                                                            |
| `script`     | non                   | texte               | aucun                                          | JavaScript en ligne à exécuter                                                                                                                                                                                                                                                                                           |
| `scriptFile` | non                   | chemin              | aucun                                          | Un chemin sous `scripts/` dans le même namespace, se terminant par `.js`                                                                                                                                                                                                                                                 |
| `class`      | `mod_event` seulement | texte               | aucun                                          | Le nom complet de la classe d'événement qu'écoute une entrée `mod_event`. Voir plus bas                                                                                                                                                                                                                                  |
| `bus`        | `mod_event` seulement | texte               | `forge`                                        | Le bus d'événements sur lequel la classe est postée. Seul `forge` est accepté sur cette version                                                                                                                                                                                                                          |
| `subclasses` | `mod_event` seulement | booléen             | `false`                                        | `true` lance aussi l'entrée pour chaque classe d'événement qui hérite de `class`                                                                                                                                                                                                                                         |
| `hook`       | `mod_event` seulement | objet               | aucun                                          | Écoute via une méthode d'un autre mod plutôt qu'un événement Forge. Prend la place de `class` ; voir Crochets hors du bus du chargeur plus bas                                                                                                                                                                           |
| `when`       | non                   | objet               | aucun                                          | Les mêmes conditions que dans les autres fichiers, comme le `when` d'une discussion : `advancement`, `dimension`, `scoreAtLeast` avec `objective`, `team`, `data`, `gate` et le reste. Vérifié pour le joueur de l'événement ; un événement sans joueur ne passe jamais un `when`                                        |
| `runs`       | non                   | texte               | aucun                                          | Lancé pour le joueur : `mypack:name` lance une fonction, `card:<id>` affiche une carte, `dialog:<id>` ouvre une discussion, `command:<line>` lance une commande, y compris une commande du pack. Sans joueur, une fonction se lance à la position de l'événement ; une carte ou une discussion est refusée au chargement |
| `cancel`     | non                   | booléen             | `false`                                        | Arrête l'événement là où il peut l'être. Indiqué pour chaque événement ci-dessous ; sur un événement qui ne peut pas être arrêté, c'est consigné et ignoré                                                                                                                                                               |
| `deny`       | non                   | texte               | aucun                                          | Affiché au joueur quand `when` échoue, sous forme de message dans la barre d'action, ou une carte comme `card:<id>`. Affiché au plus toutes les deux secondes par entrée                                                                                                                                                 |

Une entrée qui a à la fois `script` et `scriptFile` est ignorée et consignée comme erreur. Une entrée doit avoir au moins un de `runs`, `cancel` et un script, sinon elle est ignorée et consignée. Quand `when` échoue, `runs`, `cancel` et le script sont tous ignorés.

Une entrée `detector_change`, dans `assets/<namespace>/scripts/events/` :

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Clés de filtre :

| Clé           | Valeur                                      | Correspond à                                                                                                                              |
| ------------- | ------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | id de dimension, ou une liste               | La dimension où se produit l'événement                                                                                                    |
| `block`       | id de bloc, ou une forme `#`                | Le bloc posé ou cassé                                                                                                                     |
| `detector`    | nom de détecteur, ou une liste              | Le nom `detector` du bloc qui a changé                                                                                                    |
| `entity`      | id d'entité                                 | L'entité concernée par l'événement                                                                                                        |
| `item`        | id d'objet, ou une forme `#`                | L'objet tenu dans la main principale du joueur, de l'attaquant ou du poseur, voir plus bas                                                |
| `biomes`      | nom de biome, ou une liste                  | Le biome à la position de l'événement, nommé comme dans `biomes` d'une règle de carte                                                     |
| `raid`        | id de raid, ou une liste                    | Le raid concerné par l'événement, pour `raid_start`, `raid_wave` et `raid_end`. Un nom sans espace de noms prend celui du fichier du pack |
| `caveRegions` | clé de région de grotte, ou une liste       | La région de grotte à la position de l'événement. Une clé sans espace de noms prend celui du fichier du pack                              |
| `rank`        | clé de rang, ou une liste                   | Le rang que porte l'entité de l'événement, voir plus bas. Une clé sans espace de noms prend celui du fichier du pack                      |
| `gate`        | nom de porte, ou une liste                  | La porte concernée par l'événement, pour `gate_open`, `gate_unlock` et `gate_refused`                                                     |
| `portal`      | nom de portail, ou une liste                | Le portail concerné par l'événement, pour `portal_lit` et `portal_travel`                                                                 |
| `portway`     | nom de portway, ou une liste                | Le portway concerné par l'événement, pour `portway_activate` et `portway_travel`                                                          |
| `container`   | nom de conteneur, ou une liste              | Le conteneur du pack concerné par l'événement, pour `container_open` et `container_close`                                                 |
| `game`        | nom du fichier de jeu, ou une liste de noms | La partie de jeu concernée par l'événement, pour `board_move` et `board_end`, nommée comme le fichier de jeu, comme `chess`               |
| `command`     | nom de commande                             | Le nom de la commande, pour `command_run`                                                                                                 |
| `advancement` | identifiant de progrès                      | L'identifiant du progrès, pour `advancement`                                                                                              |
| `button`      | `left` ou `right`                           | Le bouton de la souris, pour `block_click`                                                                                                |
| `keybind`     | id de touche, comme `mypack:board`          | La touche pressée, pour `key_press`. Voir Fichiers de touches                                                                             |
| `stage`       | nom d'étape, ou une liste                   | L'étape qui a changé, pour `stage_change`                                                                                                 |
| `change`      | `added` ou `removed`                        | Si l'étape a été ajoutée ou retirée, pour `stage_change`                                                                                  |

Un événement sans bloc ne correspond jamais à un filtre `block`. Une entrée `entity_hurt`, `entity_spawn`, `entity_despawn` ou `player_login` qui a une clé `block` ne s'exécute donc jamais.

Le filtre `item` regarde ces mains :

- `entity_hurt` et `loot_drop` : la main principale de l'attaquant, qui peut être un mob.
- `block_break`, `player_login`, `block_harvest` et `weight_tier` : la main principale du joueur.
- `block_place` : la main avec laquelle le joueur a posé le bloc. Quand le poseur n'est pas un joueur, la main principale du poseur.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` et `trade` : la pile concernée par l'événement, celle qui est utilisée, fabriquée, ramassée, lâchée ou reçue dans l'échange.

Chaque type d'événement reçoit `pos`, `entity`, `player` et `item` en plus des valeurs ci-dessous, si bien qu'un script n'a jamais besoin de savoir pour quel événement il s'exécute. `pos` est la position de l'événement (l'origine du monde pour `server_tick` et `map_reset`). `entity` est l'entité concernée par l'événement, ou `null`. `player` est cette entité quand c'est un joueur, sinon le joueur à l'origine de l'événement, comme l'attaquant ou le tueur, ou `null`. `item` est la pile que vérifie le filtre `item`, vide quand il n'y en a pas. Les valeurs ci-dessous sont celles qu'un événement ajoute ou se nomme lui-même. Un `mod_event` reçoit ces quatre mêmes valeurs de son événement.

Types d'événements :

| Événement            | Quand il se produit                                                                                                                                                                                                                                                                            | Valeurs que reçoit le script                                                                                                                                       | `"cancel"` fonctionne                     |
| -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------- |
| `block_place`        | Un bloc est posé                                                                                                                                                                                                                                                                               | `rdpl`, `pos`, `state`, `entity` (le poseur)                                                                                                                       | Oui                                       |
| `block_break`        | Un joueur casse un bloc                                                                                                                                                                                                                                                                        | `rdpl`, `pos`, `state`, `player`                                                                                                                                   | Oui                                       |
| `entity_hurt`        | Une entité vivante, joueurs compris, est sur le point de subir des dégâts ; pas une entité invulnérable à ces dégâts, déjà morte, ni résistante au feu face aux dégâts de feu                                                                                                                  | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                               | Oui                                       |
| `entity_spawn`       | Un mob entre dans le monde pour la première fois (pas les joueurs)                                                                                                                                                                                                                             | `rdpl`, `entity`                                                                                                                                                   | Oui, et l'entité n'apparaît jamais        |
| `entity_despawn`     | Un mob disparaît, ou la suppression temporisée d'une variante d'entité y met fin                                                                                                                                                                                                               | `rdpl`, `entity`                                                                                                                                                   | Non                                       |
| `entity_tick`        | Toutes les `every` ticks (20) pour chaque entité chargée qui n'est pas un joueur. Filtres : `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                                     | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                       | Non                                       |
| `projectile_hit`     | Une flèche, une boule de feu ou un objet lancé touche une entité ou un bloc. `entity` est le projectile, donc le filtre `entity` le nomme, comme `minecraft:arrow`. Filtres : `entity`, `dimension`, `biomes`                                                                                  | `rdpl`, `entity` (le projectile), `shooter`, `target`, `hit` (`"entity"` ou `"block"`), `pos`, `player` (quand un joueur l'a tiré)                                 | Oui, et l'impact s'arrête                 |
| `player_login`       | Un joueur rejoint                                                                                                                                                                                                                                                                              | `rdpl`, `player`                                                                                                                                                   | Non                                       |
| `player_tick`        | Toutes les `every` ticks, pour chaque joueur, après le tick                                                                                                                                                                                                                                    | `rdpl`, `player`, `pos`                                                                                                                                            | Non                                       |
| `server_tick`        | Toutes les `every` ticks, une fois, après le tick                                                                                                                                                                                                                                              | `rdpl` (l'Overworld), `tick` (l'heure du monde)                                                                                                                    | Non                                       |
| `dimension_change`   | Un joueur est arrivé dans une autre dimension                                                                                                                                                                                                                                                  | `rdpl`, `player`, `from`, `to` (noms de dimension comme `minecraft:the_nether`)                                                                                    | Non                                       |
| `loot_drop`          | Un mob est mort, et son butin est sur le point d'apparaître                                                                                                                                                                                                                                    | `rdpl`, `entity`, `attacker`, `damageType` (l'id du message de dégât), `drops`                                                                                     | Non                                       |
| `loot_roll`          | Une table de butin est tirée, et son butin est sur le point d'apparaître, pour un coffre, un bloc, un mob, une prise de pêche, un cadeau, un troc ou une fouille. `"cancel"` le vide                                                                                                           | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                                  | Oui, et il vide les objets lâchés         |
| `entity_travel`      | Une entité est sur le point d'aller dans une autre dimension                                                                                                                                                                                                                                   | `rdpl`, `entity`, `from`, `to` (noms de dimension comme `minecraft:the_nether`)                                                                                    | Oui, et l'entité reste où elle est        |
| `mod_event`          | L'événement nommé par `class` se déclenche sur le serveur                                                                                                                                                                                                                                      | `rdpl`, `event`, `player`                                                                                                                                          | Oui, quand cet événement peut être annulé |
| `pregen_done`        | Une prégénération est terminée. Une prégénération arrêtée ne le déclenche pas                                                                                                                                                                                                                  | `rdpl`                                                                                                                                                             | Non                                       |
| `map_reset`          | Une réinitialisation de carte est terminée                                                                                                                                                                                                                                                     | `rdpl`, `swept`                                                                                                                                                    | Non                                       |
| `firework_burst`     | Une fusée d'un objet avec un `firework` explose                                                                                                                                                                                                                                                | `rdpl`, `firework`, `pos`                                                                                                                                          | Non                                       |
| `bell_ring`          | Un bloc de cloche d'un pack est sur le point de sonner, par un clic, un projectile ou la redstone (`"cancel"` arrête la sonnerie)                                                                                                                                                              | `rdpl`, `pos`, `state`, `player` (aucun si aucun joueur ne l'a fait sonner)                                                                                        | Oui, et la cloche reste muette            |
| `portal_lit`         | Un cadre de portail de dimension est allumé, par son allumeur ou par un fluide                                                                                                                                                                                                                 | `rdpl`, `pos` (le premier bloc du portail), `player` (aucun pour un fluide), `portal`                                                                              | Non                                       |
| `portal_travel`      | Un joueur traverse un bloc de portail de dimension                                                                                                                                                                                                                                             | `rdpl`, `pos`, `player`, `portal`                                                                                                                                  | Non                                       |
| `gate_unlock`        | Une porte s'ouvre pour un joueur, au même moment que `gate_open`                                                                                                                                                                                                                               | `rdpl`, `player`, `gate`                                                                                                                                           | Non                                       |
| `gate_refused`       | Une porte renvoie un joueur                                                                                                                                                                                                                                                                    | `rdpl`, `player`, `gate`                                                                                                                                           | Non                                       |
| `portway_activate`   | Un joueur active un portway par un clic droit                                                                                                                                                                                                                                                  | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                                      | Non                                       |
| `portway_travel`     | Un trajet par portway a passé toutes les vérifications et va avoir lieu                                                                                                                                                                                                                        | `rdpl`, `player`, `from` (le portway quitté, vide pour un objet), `to` (la cible), `portway` (la cible), `network`                                                 | Oui, le trajet est refusé                 |
| `board_move`         | Un coup a été joué dans un jeu de plateau, par un joueur ou par l'ordinateur                                                                                                                                                                                                                   | `rdpl`, `pos`, `player` (le premier détenteur en ligne du camp qui a joué, vide quand l'ordinateur a joué), `board`, `game`, `side`, `from`, `to`, `piece`         | Non                                       |
| `board_end`          | Une partie de plateau est terminée, par un résultat, un abandon, un accord ou la pendule. Terminer un plateau avec `game board end` ne le déclenche pas                                                                                                                                        | `rdpl`, `pos`, `board`, `game`, `winner` (un nom de camp, ou `draw`), `reason`                                                                                     | Non                                       |
| `container_open`     | Un joueur ouvre un bloc conteneur du pack                                                                                                                                                                                                                                                      | `rdpl`, `pos`, `player`, `container`                                                                                                                               | Non                                       |
| `gate_open`          | Une porte s'ouvre pour un joueur                                                                                                                                                                                                                                                               | `rdpl`, `player`, `gate`                                                                                                                                           | Non                                       |
| `card_show`          | Une règle de carte a montré sa carte à un joueur                                                                                                                                                                                                                                               | `rdpl`, `player`, `card`                                                                                                                                           | Non                                       |
| `hearts_change`      | Une récompense ou une perte de cœurs a été accordée à un joueur                                                                                                                                                                                                                                | `rdpl`, `player`, `reward` (le `id` de l'entrée), `loss`                                                                                                           | Non                                       |
| `player_downed`      | Un joueur tombe à terre au lieu de mourir, voir la section sur la mise à terre                                                                                                                                                                                                                 | `rdpl`, `player`, `by` (l'entité qui a porté le coup, ou vide)                                                                                                     | Non                                       |
| `player_revived`     | Un joueur à terre est relevé par un coéquipier                                                                                                                                                                                                                                                 | `rdpl`, `player`, `by` (celui qui l'a relevé)                                                                                                                      | Non                                       |
| `exposure_level`     | Le niveau d'un joueur face à un danger change, à la hausse ou à la baisse                                                                                                                                                                                                                      | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                           | Non                                       |
| `order_done`         | Une commande de travail a été remplie, une fois pour chaque joueur qu'elle récompense                                                                                                                                                                                                          | `rdpl`, `player`, `sign` (le mot `sign` de la commande)                                                                                                            | Non                                       |
| `round_start`        | Une manche commence, après la répartition des équipes                                                                                                                                                                                                                                          | `rdpl`                                                                                                                                                             | Non                                       |
| `round_end`          | Une manche se termine, par le temps, le score, un vainqueur ou une réinitialisation                                                                                                                                                                                                            | `rdpl`, `objective` (l'objectif terminé), `winner` (l'équipe gagnante ou le nom affiché du joueur, vide s'il n'y en a pas)                                         | Non                                       |
| `team_join`          | Un joueur rejoint une équipe, par une commande, une carte, un choix ou un tirage                                                                                                                                                                                                               | `rdpl`, `player`, `team` (le nom de l'équipe), `teamName` (son nom affiché)                                                                                        | Non                                       |
| `team_leave`         | Un joueur quitte une équipe, y compris en passant dans une autre                                                                                                                                                                                                                               | `rdpl`, `player`, `team` (le nom de l'équipe), `teamName` (son nom affiché)                                                                                        | Non                                       |
| `intro_done`         | Un joueur a terminé l'introduction du monde                                                                                                                                                                                                                                                    | `rdpl`, `player`                                                                                                                                                   | Non                                       |
| `player_logout`      | Un joueur quitte                                                                                                                                                                                                                                                                               | `rdpl`, `player`                                                                                                                                                   | Non                                       |
| `player_respawn`     | Un joueur a réapparu                                                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                                   | Non                                       |
| `player_death`       | Un joueur est en train de mourir                                                                                                                                                                                                                                                               | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                         | Non                                       |
| `entity_death`       | Une entité vivante autre qu'un joueur est en train de mourir                                                                                                                                                                                                                                   | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                         | Non                                       |
| `entity_phase`       | Une variante d'entité passe dans une autre phase de vie ou revient à sa base, voir la section sur les phases. Ne se déclenche pas pour un joueur                                                                                                                                               | `rdpl`, `entity`, `from`, `to` (numéros de phase, `0` pour la base)                                                                                                | Non                                       |
| `block_interact`     | Un joueur fait un clic droit sur un bloc                                                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                                 | Oui                                       |
| `item_use`           | Un joueur fait un clic droit avec un objet, dans les airs ou sur un bloc. Un clic sur un bloc peut le déclencher pour le bloc puis à nouveau pour l'objet                                                                                                                                      | `rdpl`, `pos` (nul pour un clic dans les airs), `player`, `item`, `hand`, et `state` quand un bloc a été cliqué                                                    | Oui                                       |
| `block_click`        | Un joueur fait un clic gauche ou droit sur un bloc (`"cancel"` l'arrête)                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                                 | Oui                                       |
| `entity_interact`    | Un joueur fait un clic droit sur une entité (`"cancel"` l'arrête)                                                                                                                                                                                                                              | `rdpl`, `entity`, `player`, `hand`                                                                                                                                 | Oui                                       |
| `chat`               | Un joueur envoie un message dans le chat. Un script qui renvoie le texte `"cancel"` annule le message ; tout autre texte qu'il renvoie remplace le message                                                                                                                                     | `rdpl`, `player`, `message`                                                                                                                                        | Oui                                       |
| `command_run`        | Une commande est sur le point de s'exécuter (`"cancel"` l'arrête)                                                                                                                                                                                                                              | `rdpl`, `command`, `args`, `sender`, `player` (quand un joueur l'a envoyée)                                                                                        | Oui                                       |
| `explosion`          | Une explosion est sur le point de détruire des blocs. `"cancel"` garde les blocs ; les entités sont tout de même blessées                                                                                                                                                                      | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                                  | Oui                                       |
| `advancement`        | Un joueur obtient un progrès                                                                                                                                                                                                                                                                   | `rdpl`, `player`, `id`                                                                                                                                             | Non                                       |
| `container_close`    | Un joueur ferme un bloc conteneur du pack                                                                                                                                                                                                                                                      | `rdpl`, `pos`, `player`, `container`                                                                                                                               | Non                                       |
| `inventory_change`   | Un emplacement de l'inventaire d'un joueur change. Pendant qu'une fenêtre comme un coffre est ouverte, le changement est signalé à sa fermeture                                                                                                                                                | `rdpl`, `player`, `slot`, `item`                                                                                                                                   | Non                                       |
| `server_started`     | Le serveur a démarré                                                                                                                                                                                                                                                                           | `rdpl` (la Surface)                                                                                                                                                | Non                                       |
| `server_stopping`    | Le serveur est sur le point de s'arrêter                                                                                                                                                                                                                                                       | `rdpl` (la Surface)                                                                                                                                                | Non                                       |
| `level_tick`         | Toutes les `every` ticks (20), dans chaque dimension                                                                                                                                                                                                                                           | `rdpl`, `tick`, `dimension`                                                                                                                                        | Non                                       |
| `detector_change`    | Un bloc du pack avec une clé `detector` voit sa puissance redstone s'allumer ou s'éteindre. Filtres : `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                                                                | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                                      | Non                                       |
| `block_random_tick`  | Un bloc reçoit un tick aléatoire                                                                                                                                                                                                                                                               | `rdpl`, `pos`, `state`                                                                                                                                             | Non                                       |
| `block_fall_start`   | Un bloc commence à tomber                                                                                                                                                                                                                                                                      | `rdpl`, `pos`, `state`, `entity`                                                                                                                                   | Non                                       |
| `block_fall_end`     | Un bloc qui tombe atterrit et se pose à son point de chute. Ne se déclenche pas si le bloc se brise à la place                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `entity`                                                                                                                                   | Non                                       |
| `block_pick`         | Un joueur en créatif prend un bloc avec le bouton du milieu                                                                                                                                                                                                                                    | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                           | Non                                       |
| `item_consume`       | Un joueur finit d'utiliser un objet, comme manger ou boire                                                                                                                                                                                                                                     | `rdpl`, `player`, `item`                                                                                                                                           | Non                                       |
| `item_craft`         | Un joueur retire un objet fabriqué ou cuit d'une grille de fabrication ou d'un four                                                                                                                                                                                                            | `rdpl`, `player`, `item`, `source` (`"craft"` ou `"smelt"`)                                                                                                        | Non                                       |
| `item_pickup`        | Un joueur ramasse un objet lâché                                                                                                                                                                                                                                                               | `rdpl`, `player`, `item`                                                                                                                                           | Non                                       |
| `item_toss`          | Un joueur lâche un objet                                                                                                                                                                                                                                                                       | `rdpl`, `player`, `item`                                                                                                                                           | Non                                       |
| `block_harvest`      | Un joueur récolte une culture mûre par un clic droit, voir la section sur la récolte au clic droit                                                                                                                                                                                             | `rdpl`, `pos`, `state` (la culture avant sa récolte), `player`, `fortune`, `replant`                                                                               | Non                                       |
| `trade`              | Un joueur termine un échange avec un villageois                                                                                                                                                                                                                                                | `rdpl`, `entity` (le villageois), `player`, `item` (ce que le joueur a obtenu), `bought`, `boughtSecond`, `sold` (piles d'objets de l'échange)                     | Non                                       |
| `weight_tier`        | Le poids porté par un joueur passe dans un autre palier de la règle des poids d'objets, ou sort de tous les paliers                                                                                                                                                                            | `rdpl`, `player`, `from`, `to` (numéros de palier comptés à partir de `0`, `-1` pour aucun palier)                                                                 | Non                                       |
| `structure_place`    | Une structure d'un pack est écrite dans le monde : une carte de structure, un donjon ou une parcelle de village. Elle se déclenche une fois pour chaque structure, dans le chunk qui contient son origine, et s'exécute pendant la génération du monde                                         | `rdpl`, `pos` (l'origine de la structure), `id` (la clé de la structure), `dimension`                                                                              | Non                                       |
| `structure_respawn`  | Une structure qui réapparaît a été réinitialisée (sa règle `respawn` a été exécutée)                                                                                                                                                                                                           | `rdpl`, `pos` (l'origine de la structure), `id` (la clé de la structure), `dimension`                                                                              | Non                                       |
| `raid_start`         | Un raid commence, sans joueur                                                                                                                                                                                                                                                                  | `rdpl`, `raid` (l'identifiant du raid), `waves` (le nombre de vagues qu'il compte)                                                                                 | Non                                       |
| `raid_wave`          | Une vague d'un raid arrive, sans joueur                                                                                                                                                                                                                                                        | `rdpl`, `raid`, `wave` (la vague arrivée), `waves`                                                                                                                 | Non                                       |
| `raid_end`           | Un raid se termine, gagné ou perdu, sans joueur                                                                                                                                                                                                                                                | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` pour une victoire)                                                                                                  | Non                                       |
| `dialog_pick`        | Un joueur choisit une réplique, après ses `sets`, `runs`, `card` et `loot`, avant que la discussion passe à son nœud suivant                                                                                                                                                                   | `rdpl`, `dialog`, `node`, `reply` (le numéro choisi), `text` (le texte de la réplique)                                                                             | Non                                       |
| `dialog_end`         | Une discussion se termine, après l'exécution de sa fonction `closes`                                                                                                                                                                                                                           | `rdpl`, `dialog`, `node`                                                                                                                                           | Non                                       |
| `environment_change` | Un environnement s'active ou se désactive dans une dimension, par une commande ou une saison. Charger un monde sauvegardé ne le déclenche jamais                                                                                                                                               | `rdpl`, `dimension`, `environment` (le premier environnement activé, ou vide), `entered` et `left` (listes de noms), `pos` (le point d'apparition de la dimension) | Non                                       |
| `dice_roll`          | Un jet de `/rdplserver game` ou d'un objet qui `rolls` est annoncé, après ses règles de carte                                                                                                                                                                                                  | `rdpl`, `pos`, `player` (aucun pour la console ou un bloc de commande), `what`, `total`                                                                            | Non                                       |
| `key_press`          | Un joueur appuie sur une touche d'un pack, après le démarrage de son `runs`. Le `cooldown` de la touche s'applique d'abord, donc un appui pendant ce délai ne déclenche rien. Voir Fichiers de touches                                                                                         | `rdpl`, `player`, `keybind` (l'id de la touche)                                                                                                                    | Non                                       |
| `stage_change`       | Une étape est ajoutée à un joueur ou retirée, par une commande, un script ou un autre mod, sur les étapes de tag d'un pack ou sur GameStages quand il est présent. Elle ne se déclenche qu'une fois par vrai changement : ajouter une étape que le joueur possède déjà ne déclenche rien       | `rdpl`, `player`, `stage` (le nom de l'étape), `change` (`"added"` ou `"removed"`), `added` (`true` pour une étape ajoutée)                                        | Non                                       |
| `air_click`          | Un joueur fait un clic gauche dans le vide : le bras se balance sans bloc ni entité touchée. Il ne se déclenche que pour la main principale, jamais quand le même tick a touché une entité ou un bloc, jamais quand le serveur trouve un bloc à portée du joueur, et jamais pour un spectateur | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                                      | Non                                       |

Un script dont la valeur finale est le texte `"cancel"` annule l'événement là où le tableau indique que cela fonctionne. Un événement déjà annulé par une règle de zone ou par un autre mod n'atteint jamais un script. `entity_despawn` ne se déclenche pas pour les morts, les déchargements de chunks ni `/kill`.

Les types plus récents ne lisent que certaines clés de filtre :

- `player_tick`, `dimension_change`, `chat` et `inventory_change` lisent `dimension`, `item`, `biomes` et `caveRegions`.
- `loot_drop`, `entity_travel`, `map_reset`, `pregen_done`, `card_show`, `order_done`, `dialog_pick`, `dialog_end`, `hearts_change`, `player_downed`, `player_revived`, `exposure_level`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `entity_phase`, `entity_interact`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier`, `team_join`, `team_leave`, `intro_done` et `dice_roll` lisent `dimension`, `entity`, `item`, `rank`, `biomes` et `caveRegions`.
- `loot_roll` lit `dimension`, `entity`, `table` et `targetType`.
- `block_interact`, `block_harvest`, `block_place`, `block_break`, `entity_hurt`, `entity_spawn` et `entity_despawn` lisent toutes les clés.
- `block_click` lit `dimension`, `block`, `item`, `biomes`, `caveRegions` et `button`.
- `block_random_tick`, `block_fall_start` et `block_fall_end` lisent `dimension`, `block`, `biomes` et `caveRegions` ; `block_pick` lit `dimension`, `block`, `item` et `biomes`.
- `bell_ring` lit `dimension` et `block`.
- `entity_tick` et `explosion` lisent `dimension`, `entity`, `biomes` et `caveRegions` ; `projectile_hit` lit `dimension`, `entity` et `biomes`, où `entity` nomme le projectile.
- `structure_place`, `structure_respawn` et `firework_burst` lisent `dimension`, `biomes` et `caveRegions` ; `environment_change` et `level_tick` lisent `dimension`.
- `raid_start`, `raid_wave` et `raid_end` lisent `dimension` et `raid`.
- `gate_open`, `gate_unlock` et `gate_refused` lisent `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` et `gate`. `portal_lit` et `portal_travel` lisent la même chose avec `portal`, `portway_activate` et `portway_travel` avec `portway`, et `container_open` avec `container`. `container_close` ne lit que `container`.
- `board_move` et `board_end` lisent `dimension` et `game` ; `command_run` lit `dimension` et `command` ; `advancement` lit `dimension` et `advancement`.
- `mod_event` lit `dimension` et `rank`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` et les événements de script qu'un pack nomme lui-même ne lisent aucune clé de filtre.
- `key_press` lit `dimension` et `keybind`.
- `stage_change` lit `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` et `change`.
- `air_click` lit `dimension`, `item`, `biomes` et `caveRegions`.

`rank` prend la clé d'une définition de rang, ou une liste de clés, et correspond lorsque l'entité concernée par l'événement porte l'un de ces rangs. Une clé sans espace de noms prend l'espace de noms du fichier de pack où se trouve le filtre. Les événements dont l'entité n'a pas de rang ne correspondent jamais à un filtre `rank`. `rdpl.rank(entity)` donne à un script la même clé sous forme de texte, ou une chaîne vide pour une entité sans rang.

Si le filtre contient une clé que l'événement ne lit pas, l'entrée est ignorée et le journal indique `the <event> event does not read the filter key '<key>', skipping the entry`.

Remarques sur les clés de filtre et le timing :

- `entity` accepte des ids d'entité, les genres `#monster`, `#creature`, `#ambient` et `#water_creature`, et des tags de types d'entités avec un espace de noms, comme `#minecraft:skeletons`.
- Dans `loot_drop`, `entity` est le mob mort et `item` est l'objet que tient son tueur. Dans `entity_travel`, `entity` est le voyageur.
- `player_tick` et `server_tick` s'exécutent toutes les 20 ticks, sauf si `every` indique autre chose.
- Un `projectile_hit` annulé laisse le projectile poursuivre sa course : il n'est pas retiré, n'inflige aucun dégât et ne se plante pas. L'entrée s'exécute une fois pour chaque entité ou bloc que traverse le projectile, et les ticks suivants à l'intérieur de la même cible sont annulés sans l'exécuter à nouveau. Un mur épais l'exécute une fois pour chaque bloc que traverse le projectile.
- `server_tick` s'exécute une fois par intervalle pour tout le serveur, sur l'horloge de l'Overworld, et n'a pas de joueur.
- `detector_change` se déclenche à la fin du tick du monde, après que l'état `powered` du bloc a changé. `state` est l'état du détecteur après le basculement et `powered` est la nouvelle valeur. Il n'a pas de joueur et ne peut pas être annulé, donc un `runs` qui demande un joueur est refusé. Un détecteur posé à côté d'une puissance redstone ne se déclenche pas pour la puissance qu'il avait déjà.

Si un script d'un type plus récent (`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel`, `mod_event`) échoue ou dépasse la limite de temps, il est désactivé jusqu'au prochain rechargement. Le journal indique `Script <name> is turned off until the next reload`. Les scripts des anciens types continuent de tourner.

Dans un script `loot_drop`, `drops` est la liste de ce que le mob laisse tomber :

- `drops.size()` donne le nombre de piles.
- `drops.stack(index)` donne la pile d'objets à cet index.
- `drops.remove(index)` retire la pile à cet index.
- `drops.clear()` retire toutes les piles.
- `drops.add(item, count)` ajoute une pile qui apparaît à l'endroit où le mob est mort.

Un script peut ajouter au plus 32 piles par mort. En ajouter davantage lève une erreur avec le message `A loot_drop script can add at most 32 stacks`. Un objet inconnu ou un nombre inférieur à 1 lève une erreur avec le message `Unknown item`. Les deux arrêtent le script comme toute autre erreur de script.

`drops`, dans `loot_roll`, est la liste que la table a tirée, et elle a les mêmes méthodes. La limite de 32 piles s'applique par tirage, et l'erreur affiche `A loot_roll script can add at most 32 stacks`.

`targetType` vaut `chest`, `block`, `entity`, `fishing`, `gift`, `barter` ou `archaeology`, repris du début du chemin de la table tirée. Une table dont le chemin est autre a le type `other`.

`mod_event` permet à un script d'écouter un événement d'un autre mod, ou un événement du jeu lui-même, par son nom de classe. Mettez le nom complet de la classe dans `class`. RDPL journalise le problème et ignore l'entrée dans ces cas :

- `class` manque : `a mod_event needs a class`
- aucune classe de ce nom n'existe : `the class <name> was not found`
- la classe n'est pas une classe d'événement qu'on peut écouter : `the class <name> is not a Forge event`
- `bus` ne nomme aucun bus connu : `the bus <bus> is not known, use one of forge, ignoring it`.
- La classe est abstraite et `subclasses` n'est pas `true` : `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Tous les événements qu'un script peut écouter sont postés sur le bus `forge`. Une classe postée sur le bus de mod (qui implémente `IModBusEvent`, comme `ModConfigEvent$Loading`) se déclenche pendant le chargement du jeu, avant la lecture des packs, donc le journal avertit `<name> is posted on the mod bus, never on the forge bus, so this entry never runs`. Chaque entrée gardée écrit dans le journal la ligne `mod_event hears <name> on the forge bus`, pour qu'on voie à quoi chaque entrée écoute.

Seule la classe exacte compte, sauf si `subclasses` vaut `true`. Avec lui, un événement de n'importe quelle classe qui hérite de `class` déclenche aussi le script, et la ligne du journal se termine par `, and every event that extends it`.

Le script ne tourne que sur le thread du serveur. Il tourne dans le monde de l'entité ou du monde de l'événement, ou dans l'Overworld quand l'événement n'en a aucun. Si le script provoque lui-même un autre événement de la même classe, cet événement ne relance pas le script.

Le script reçoit `rdpl`, `event` (l'objet événement) et `player` (le joueur concerné par l'événement, ou `null`). `every` et les autres clés fonctionnent comme pour tout événement. Un résultat `"cancel"` annule l'événement quand il peut l'être.

#### Crochets hors du bus du chargeur

Certains mods gardent leur propre bus d'événements et ne publient jamais sur Forge. Une entrée `mod_event` avec un `hook` au lieu d'un `class` enregistre un seul écouteur sur ce bus, par une méthode que le mod propose à cet effet, et lance le script chaque fois que le mod appelle l'écouteur.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Clé      | Requis | Valeur | Rôle                                                                                                                                                                            |
| -------- | ------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | oui    | texte  | Le nom complet de la classe qui porte la méthode, ou la classe qui porte `field`                                                                                                |
| `field`  | non    | texte  | Un champ statique de `class` dont la valeur est l'objet sur lequel appeler la méthode. Omettez-le quand la méthode est statique                                                 |
| `method` | oui    | texte  | La méthode qui reçoit l'écouteur. Elle doit prendre exactement un paramètre, et ce paramètre doit être une interface. Nommez une surcharge parmi plusieurs par `register(Type)` |

Une entrée prend `hook` ou `class`, jamais les deux, et `hook` n'est lu que pour un `mod_event`. `every`, `filter` avec `dimension` et `rank`, et les autres clés fonctionnent comme pour tout `mod_event`. Le script reçoit `args`, la liste des arguments que le mod a passés à l'écouteur, et `rdpl`. Il reçoit aussi `player` quand un des arguments est un joueur. Un résultat `"cancel"` n'est renvoyé au mod que lorsque la méthode de l'écouteur renvoie un booléen.

Quand le mod appelle l'écouteur sur le thread du serveur, le script tourne aussitôt. Un appel depuis le thread principal du client est abandonné. Un appel depuis un autre thread pendant qu'un serveur tourne est mis dans une file de 256, que le tick suivant du serveur lance en l'exécutant, et le mod reçoit tout de suite la valeur zéro. Une fois la file pleine, les nouveaux appels sont abandonnés. Sans serveur en marche, l'appel est abandonné.

Une classe pas encore chargée, ou un champ sans valeur avant le démarrage du serveur, n'est pas une erreur : l'entrée attend et réessaie une fois le serveur démarré. Lors d'un rechargement après le démarrage du serveur, le même cas est refusé aussitôt. Un rechargement n'enregistre pas de second écouteur pour un crochet qui en a déjà un.

| Cas                                          | Ligne de journal                                                                                                |
| -------------------------------------------- | --------------------------------------------------------------------------------------------------------------- |
| Pas prêt avant le démarrage du serveur       | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                         |
| Écouteur enregistré, première fois seulement | `<id>: mod_event hook registered one listener through <key>`                                                    |
| Entrée chargée, à chaque chargement          | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                    |
| Classe absente                               | `<id>: hook class <class> was not found, ignoring it`                                                           |
| Champ absent                                 | `<id>: hook field <field> was not found in <class>, ignoring it`                                                |
| Champ illisible                              | `<id>: hook field <field> could not be read: <error>, ignoring it`                                              |
| Champ vide                                   | `<id>: hook field <field> of <class> has no value, ignoring it`                                                 |
| Méthode absente                              | `<id>: hook method <method> was not found in <class>, ignoring it`                                              |
| Plusieurs surcharges                         | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`              |
| Pas statique, sans champ                     | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                             |
| Mauvais nombre de paramètres                 | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                         |
| Le paramètre n'est pas une interface         | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                     |
| Échec de l'appel du mod                      | `<id>: the mod_event hook call <key> failed: <error>`                                                           |
| `hook` sur un autre type d'événement         | `<id>: hook is only read for a mod_event, ignoring the entry`                                                   |
| `hook` et `class` ensemble                   | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                              |
| `class` ou `method` manquant                 | `<id>: a hook needs a class and a method, ignoring it`                                                          |
| File d'attente pleine                        | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, une fois par rafale |

Dans ces lignes, `<id>` est le namespace du pack et le fichier de l'entrée, et `<key>` est la classe, le champ s'il y en a un, et la méthode écrite `classe.champ#méthode`, comme `mymod.api.MyBus.INSTANCE#register`.

#### Messages d'un client

Un script client envoie un message au serveur avec `rdpl.send(name, values)`, et une entrée d'événement de script nommée `pack:<name>` avec `"from": "client"` le reçoit. Le serveur n'écoute que ce que l'entrée accepte.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

Côté client, `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` l'envoie. Le nom est `<namespace>:<path>` en minuscules, et l'`event` de l'entrée vaut `pack:` suivi de ce nom.

| Clé       | Requis          | Valeur               | Défaut   | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                     |
| --------- | --------------- | -------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `from`    | non             | `server` ou `client` | `server` | `client` fait entendre à l'entrée les messages des clients, et eux seuls : un événement `pack:` émis par un script serveur ne lui parvient jamais. Lu seulement pour un événement `pack:`. Toute autre valeur est consignée et l'entrée ignorée                                                                                                                                                                          |
| `accepts` | `from` `client` | objet                | aucun    | Les valeurs que le message peut contenir, une règle par nom. Une liste donne les textes ou nombres autorisés. `{ "min": 1, "max": 5 }` est un nombre dans cet intervalle. `{ "length": 40 }` est un texte d'au plus ce nombre de caractères. Chaque valeur nommée doit être présente, et toute autre valeur fait rejeter tout le message. Lu seulement pour une entrée `from` `client`, et l'entrée est ignorée sans lui |
| `every`   | non             | entier, ticks        | `1`      | Pour une entrée `from` `client`, le délai minimal entre deux messages de ce nom venant d'un même joueur. Un message plus rapproché est rejeté, sans rien consigner                                                                                                                                                                                                                                                       |

Le script de l'entrée tourne sur le serveur, pour le joueur qui envoie. Il reçoit `rdpl`, `player`, `pos` (le bloc où se tient le joueur) et `message`, un objet contenant les valeurs vérifiées. Celles-ci ne sont jamais réparties dans les autres noms : un client ne peut donc pas écraser `rdpl` ou `player`. Les `runs`, `when`, `cancel` et `deny` de l'entrée fonctionnent comme pour toute entrée.

Un message contient un objet plat de textes, de nombres et de `true` ou `false`, d'au plus 2048 octets de JSON, sous un nom d'au plus 96 caractères. `rdpl.send` refuse un mauvais nom, une valeur imbriquée ou un texte trop long comme erreur de script, et n'envoie rien. Le serveur rejette un message sans entrée correspondante, un message que les règles `accepts` ne valident pas, ou un message mal formé ou trop gros. Un rejet est consigné une fois par nom et par raison, jusqu'au prochain rechargement :

`Client message '<name>' from <player> dropped: <reason>`

où la raison vaut `no entry`, `not accepted` ou `malformed`. Une entrée avec un `from` inconnu, une entrée `from` `client` sans `accepts`, un nom qui ne commence pas par `pack:`, ou un `accepts` sur une entrée qui n'est pas `from` `client`, est consignée et ignorée. Une mauvaise règle dans `accepts` ignore aussi l'entrée.

### Fichiers de touches

`data/<namespace>/keybinds/*.json` (client RDPL)

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier déclare une touche. Le client l'ajoute à l'écran des commandes, sous sa `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Quand le joueur appuie sur la touche, le client n'envoie au serveur que l'id de la touche. Le serveur démarre alors `runs` pour ce joueur, s'il y en a un, et déclenche toute entrée `key_press` de la touche. Les deux attendent `cooldown`, compté en ticks et vérifié côté client comme côté serveur. Le client ne peut que dire quelle touche déclarée a été pressée : une touche n'a donc besoin ni de script client ni d'une liste de valeurs acceptées.

L'id de la touche est son espace de noms et le nom de son fichier sans `.json`, comme `mypack:board`. Une entrée `key_press` le nomme avec la clé de filtre `keybind`.

`command` donne aux clients vanilla la même action par une commande de pack : l'exécuter fait ce qu'un appui fait, avec le même `cooldown`, la même fonction et la même entrée `key_press`. La commande apparaît après `/reload` ou un redémarrage, pas après le seul `/rdplserver reload`.

Une touche est une fonctionnalité du client RDPL, comme une texture : un client vanilla n'a pas la touche. Un fichier de touche ajouté ou retiré pendant que le jeu tourne demande un redémarrage.

| Clé        | Requis | Valeur            | Défaut | Rôle                                                                                                                                                                                                                                       |
| ---------- | ------ | ----------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `key`      | oui    | nom de touche     | aucun  | Un nom de touche vanilla, comme `key.keyboard.g` ou `key.mouse.left` ; les boutons de souris fonctionnent aussi. Un nom inconnu est consigné et la touche n'est pas enregistrée                                                            |
| `name`     | oui    | texte             | aucun  | L'étiquette dans l'écran des commandes. Une clé de langue comme `key.mypack.board` y est traduite, un texte simple s'affiche tel quel. Un nom avec un deux-points, ou déjà utilisé par une autre touche, est consigné et le fichier ignoré |
| `category` | non    | texte             | `RDPL` | Le groupe où la touche se range dans l'écran des commandes                                                                                                                                                                                 |
| `runs`     | non    | texte             | aucun  | Démarré pour le joueur à chaque appui, sous les formes que prend `runs` dans un événement de script : une fonction, `card:<id>`, `dialog:<id>` ou `command:<line>`                                                                         |
| `cooldown` | non    | entier, ticks     | `0`    | Le délai minimal entre deux appuis sur cette touche. Une valeur inférieure à `0` compte comme `0`                                                                                                                                          |
| `command`  | non    | nom en minuscules | aucun  | Une commande de pack de ce nom, faite de lettres minuscules, de chiffres et de tirets bas. Elle demande un `runs` qui soit une fonction. Sinon la commande est consignée et abandonnée, et la touche fonctionne quand même                 |
| `requires` | non    | liste de chaînes  | aucun  | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                   |

Un fichier sans `key` ni `name` est consigné et ignoré.

### Fichiers de noms de mods

`<namespace>/mod_names/*.json` (client RDPL)

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier renomme un mod chargé : son entrée dans la liste des mods de Forge, et la ligne de nom du mod que JEI et HWYLA affichent dans les infobulles d'objets, qui reprend le même nom.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Clé           | Requis        | Valeur             | Défaut | Rôle                                                                                                                     |
| ------------- | ------------- | ------------------ | ------ | ------------------------------------------------------------------------------------------------------------------------ |
| `mod`         | oui           | identifiant de mod | aucun  | Le mod à renommer. Un fichier sans `mod` est consigné et ignoré                                                          |
| `name`        | l'un des deux | texte              | aucun  | Le nouveau nom du mod                                                                                                    |
| `description` | l'un des deux | texte              | aucun  | La nouvelle description du mod dans la liste des mods                                                                    |
| `requires`    | non           | liste de chaînes   | aucun  | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents, comme dans toute définition |

Un fichier doit avoir au moins l'un de `name` et `description`. Un mod qui n'est pas chargé est ignoré avec une ligne de journal, et quand deux fichiers nomment le même mod, le dernier remplace le premier. Les fichiers de noms de mods sont une fonctionnalité du client RDPL : ils sont donc désactivés quand l'option `vanillaClients` de la configuration du serveur est activée.

### Fichiers de HUD

`data/<namespace>/hud/*.json` (client RDPL)

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Chaque fichier dessine une rangée de parties sur le HUD en jeu. Le client la dessine à partir des valeurs synchronisées que lui envoie le serveur : un script serveur qui change une valeur synchronisée fait donc bouger la barre. Aucun script ne tourne côté client pour elle, sauf si une partie est de type `script`, voir [Scripts HUD](#scripts-hud).

```json
{
  "anchor": "top_right", "offset": [-8, 8],
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "icon", "texture": "mypack:textures/gui/mana.png" },
    { "type": "bar", "value": "{mana}", "max": "{mana_max}", "color": "#3366FF", "width": 80 },
    { "type": "text", "text": "{mana} / {mana_max}" }
  ]
}
```

Les parties se placent sur une seule rangée, de gauche à droite, avec un petit espace entre elles. Une `line` ne prend aucune place dans la rangée. Les `x` et `y` de chaque partie la déplacent depuis sa place. Le `offset` du fichier déplace toute la rangée depuis son ancrage. Une partie inutilisable est consignée et ignorée, et un fichier sans aucune partie utilisable est consigné et ignoré.

Dans `value` et `max`, un `{name}` qui forme toute la valeur lit le nombre synchronisé de ce nom. Dans `text`, `{name}` est remplacé par la valeur synchronisée, et `{name|repli}` affiche le repli tant que rien n'est défini.

Quatre valeurs sont intégrées, et une partie les lit par leur nom dans `value`, `max` et `text`, comme une valeur synchronisée. Les vérifications `show` du fichier ne les voient pas :

| Nom             | Valeur                                                                                                                                         |
| --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `screen_width`  | La largeur de l'écran en pixels à l'échelle de l'interface                                                                                     |
| `screen_height` | La hauteur de l'écran en pixels à l'échelle de l'interface                                                                                     |
| `mouse_x`       | La place horizontale de la souris en pixels à l'échelle de l'interface. Sans écran ouvert, elle lit le centre de l'écran                       |
| `mouse_y`       | La place verticale de la souris en pixels à l'échelle de l'interface, comptée depuis le haut. Sans écran ouvert, elle lit le centre de l'écran |

Une valeur synchronisée du même nom ne s'affiche jamais : c'est la valeur intégrée qui l'emporte.

Clés du fichier :

| Clé        | Requis | Valeur                                                                                               | Défaut     | Rôle                                                                                                            |
| ---------- | ------ | ---------------------------------------------------------------------------------------------------- | ---------- | --------------------------------------------------------------------------------------------------------------- |
| `requires` | non    | liste de chaînes                                                                                     | aucun      | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents                     |
| `anchor`   | non    | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` ou `bottom_right` | `top_left` | Où se place la rangée sur l'écran. Toute autre valeur est consignée et le fichier ignoré                        |
| `offset`   | non    | `[x, y]`, deux nombres entiers                                                                       | `[0, 0]`   | Déplace la rangée depuis son ancrage, en pixels. Tout autre nombre d'éléments est consigné et le fichier ignoré |
| `show`     | non    | objet                                                                                                | toujours   | Quand la rangée s'affiche, avec les clés d'affichage ci-dessous                                                 |
| `parts`    | oui    | liste d'objets                                                                                       | aucun      | Les parties, dessinées de gauche à droite. Voir les clés de partie ci-dessous                                   |

Clés d'affichage. Sans `show`, la rangée s'affiche toujours, et chaque clé est testée au moment où la rangée est dessinée :

| Clé        | Requis | Valeur                                     | Défaut | Rôle                                                                                                                                                                                |
| ---------- | ------ | ------------------------------------------ | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | non    | nom de valeur synchronisée                 | aucun  | La valeur synchronisée que testent les clés ci-dessous. Sans `synced`, elles ne testent rien                                                                                        |
| `is`       | non    | texte, nombre ou vrai/faux                 | aucun  | Avec `synced` : la valeur doit être égale à celle-ci                                                                                                                                |
| `isNot`    | non    | texte, nombre ou vrai/faux                 | aucun  | Avec `synced` : la valeur ne doit pas être égale à celle-ci                                                                                                                         |
| `atLeast`  | non    | nombre                                     | aucun  | Avec `synced` : la valeur doit être un nombre, égal ou supérieur à celui-ci                                                                                                         |
| `atMost`   | non    | nombre                                     | aucun  | Avec `synced` : la valeur doit être un nombre, égal ou inférieur à celui-ci                                                                                                         |
| `above`    | non    | nombre                                     | aucun  | Avec `synced` : la valeur doit être un nombre strictement supérieur à celui-ci                                                                                                      |
| `below`    | non    | nombre                                     | aucun  | Avec `synced` : la valeur doit être un nombre strictement inférieur à celui-ci                                                                                                      |
| `set`      | non    | booléen                                    | `true` | Avec `synced` : `true` exige que la valeur soit définie, y compris par un défaut. `false` n'affiche la rangée que tant que la valeur n'est pas définie                              |
| `data`     | non    | une vérification, ou une liste             | aucun  | Vérifications comme dans la section des données synchronisées, toutes doivent être vraies                                                                                           |
| `stage`    | non    | nom d'étape, ou une liste                  | aucun  | Affichée seulement tant que le client détient toutes les étapes listées                                                                                                             |
| `notStage` | non    | nom d'étape, ou une liste                  | aucun  | Masquée tant que le client détient l'une des étapes listées                                                                                                                         |
| `holds`    | non    | id d'objet, tag `#`, ou `*`                | aucun  | Affichée seulement tant que la main principale ou la main secondaire tient un objet correspondant                                                                                   |
| `screen`   | non    | `none`, `any`, ou un nom de classe d'écran | `any`  | `none` n'affiche que sans écran ouvert, `any` seulement pendant qu'un écran est ouvert. Un nom de classe, comme `InventoryScreen`, désigne cet écran, sans tenir compte de la casse |

Clés de partie. Chaque partie prend `type` (obligatoire), `x` et `y` (nombres entiers, `0` par défaut) et `alpha` (de 0 à 1, `1` par défaut) :

| Clé         | Utilisée par                               | Valeur                                                                     | Défaut                                                         | Rôle                                                                                                                                      |
| ----------- | ------------------------------------------ | -------------------------------------------------------------------------- | -------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | chaque partie                              | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` ou `script` | aucun                                                          | La partie à dessiner. Toute autre valeur est consignée et la partie ignorée. Une partie `script` prend aussi `script` ou `scriptFile`     |
| `text`      | `text`                                     | texte avec `{name}` ou `{name\|repli}`                                     | vide                                                           | Le texte dessiné. Sa largeur est mesurée sur le texte                                                                                     |
| `texture`   | `icon` obligatoire, `rectangle` facultatif | chemin de texture, `namespace:path`                                        | aucun                                                          | L'image dessinée. Une icône sans texture est consignée et ignorée. Un rectangle avec une texture dessine l'image à la place de sa couleur |
| `item`      | `item` obligatoire                         | id d'objet                                                                 | aucun                                                          | L'objet dessiné. Une partie sans objet est consignée et ignorée                                                                           |
| `value`     | `bar`                                      | nombre, ou `{name}` pour un nombre synchronisé                             | `0`                                                            | Le remplissage de la barre, par rapport à `max`                                                                                           |
| `max`       | `bar`                                      | nombre, ou `{name}` pour un nombre synchronisé                             | `100`                                                          | La valeur qui remplit la barre                                                                                                            |
| `color`     | `bar`, `rectangle`, `line`                 | couleur hexadécimale                                                       | `#FFFFFF`                                                      | Le remplissage d'une barre, la couleur d'un rectangle ou d'une ligne                                                                      |
| `back`      | `bar`                                      | couleur hexadécimale                                                       | `#000000`                                                      | Le fond derrière une barre                                                                                                                |
| `from`      | `gradient`                                 | couleur hexadécimale                                                       | `#FFFFFF`                                                      | La couleur de départ d'un dégradé                                                                                                         |
| `to`        | `gradient` ; `line` obligatoire            | couleur hexadécimale pour un dégradé ; `[x, y]` pour une ligne             | `#000000` pour un dégradé                                      | Pour une ligne, le point d'arrivée, relatif à la place de la partie                                                                       |
| `direction` | `gradient`                                 | `vertical` ou `horizontal`                                                 | `vertical`                                                     | Le sens du dégradé. Toute autre valeur se lit comme `vertical`                                                                            |
| `width`     | toute partie sauf `text`                   | nombre entier de pixels                                                    | barre `80` ; icône, objet, rectangle, dégradé `16` ; ligne `1` | La largeur de la partie                                                                                                                   |
| `height`    | toute partie sauf `text` et `line`         | nombre entier de pixels                                                    | barre `8` ; autres `16`                                        | La hauteur de la partie                                                                                                                   |

Une couleur hexadécimale s'écrit comme partout ailleurs dans une définition, avec ou sans `#` au début.

### Événements client

`data/<namespace>/scripts/client/*.json` (client RDPL)

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Un événement client s'exécute sur le client. Chaque entrée nomme un type d'événement et au moins une action : afficher ou masquer des éléments du HUD, jouer un son, ajouter une ligne de débogage, changer la couleur de surbrillance d'un bloc, ou lancer un script. Une entrée sans aucune de ces actions est consignée et ignorée. Un événement client n'a ni `runs` ni `cooldown`, et n'envoie rien au serveur de lui-même : pour un appui, utilisez une touche, et pour un message, le `rdpl.send` d'un script.

```json
{ "event": "client_tick", "every": 10, "when": { "dimension": "minecraft:overworld" }, "hide": ["mypack:mana"] }
```

```json
{ "event": "debug_text", "line": "Mana {mana} / {mana_max}", "side": "right" }
```

```json
{ "event": "tooltip", "filter": { "item": "minecraft:clock" }, "scriptFile": "scripts/clock_tip.js" }
```

```json
{ "event": "client_event", "class": "net.minecraftforge.client.event.ScreenEvent$Init$Post", "script": "rdpl.actionbar('Opened ' + event.getScreen().getClass().getSimpleName());" }
```

| Type              | Se déclenche                                                                                                                                                  |
| ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `client_start`    | Une fois, au premier tick client après le lancement du jeu. Il n'a pas de joueur, donc une entrée avec `when` ne s'exécute jamais                             |
| `client_login`    | À chaque fois que le client rejoint un monde                                                                                                                  |
| `client_logout`   | Quand le client quitte un monde. Il n'a pas de joueur, donc une entrée avec `when` ne s'exécute jamais                                                        |
| `client_tick`     | Toutes les `every` ticks client, pour le joueur. `every` vaut `20` par défaut et doit être au moins `1`                                                       |
| `debug_text`      | À chaque construction de l'écran F3, pendant que les infos de débogage s'affichent. Sa `line` s'ajoute à gauche, ou à droite avec `side`                      |
| `block_highlight` | À chaque fois que le contour d'un bloc est sur le point d'être dessiné. L'entrée dessine une boîte de sa `color` à son `alpha`, à la place du contour vanilla |
| `tooltip`         | À chaque construction d'une info-bulle d'objet, après les lignes propres au pack. Seul son script tourne                                                      |
| `screen_open`     | Avant l'ouverture d'un écran, jamais pour un écran qui se ferme. `"cancel"` empêche l'écran de s'ouvrir                                                       |
| `key_press`       | Quand la touche d'un fichier de touches est pressée, telle que le serveur l'entend. L'entrée nomme la touche dans `key`                                       |
| `client_event`    | Quand un événement Forge de la classe indiquée dans `class` est posté côté client, pendant qu'un joueur est présent                                           |

`hud_draw` n'est pas un type à part : c'est une partie de script d'un fichier HUD, voir [Scripts HUD](#scripts-hud). `screen_close` est refusé au chargement avec `not available on this version yet`.

Un événement client accepte un `filter` avec `dimension`, `item` pour `tooltip`, et `block` et `item` pour `block_highlight`. `every` ne compte que pour `client_tick` ; sur tout autre type, il est consigné et ignoré.

Clés d'événement client :

| Clé          | Requis                        | Valeur                               | Défaut    | Rôle                                                                                                                                                           |
| ------------ | ----------------------------- | ------------------------------------ | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | non                           | liste de chaînes                     | aucun     | Identifiants de mod, espaces de noms de pack ou options `config:` qui doivent être présents                                                                    |
| `event`      | oui                           | un des types ci-dessus               | aucun     | Le type d'événement. Un type inconnu ou absent est consigné et l'entrée ignorée                                                                                |
| `every`      | non                           | entier de ticks, au moins 1          | `20`      | Ticks client entre deux exécutions, pour `client_tick` seulement                                                                                               |
| `filter`     | non                           | objet                                | tous      | Les clés de filtre ci-dessus                                                                                                                                   |
| `when`       | non                           | objet                                | aucun     | Conditions que le client peut tester. Une clé qu'il ne peut pas lire refuse l'entrée, et le journal nomme la clé (voir plus bas)                               |
| `show`       | non                           | liste d'identifiants de fichiers HUD | aucun     | Réaffiche ces éléments du HUD, comme `mypack:mana`                                                                                                             |
| `hide`       | non                           | liste d'identifiants de fichiers HUD | aucun     | Masque ces éléments jusqu'à ce qu'un `show` pour le même identifiant s'exécute                                                                                 |
| `sound`      | non                           | id d'événement sonore                | aucun     | Joue ce son dans la catégorie UI, sans position. Un id non enregistré est consigné une fois et ne joue rien                                                    |
| `volume`     | non                           | nombre                               | `1.0`     | Le volume du son                                                                                                                                               |
| `pitch`      | non                           | nombre                               | `1.0`     | La hauteur du son                                                                                                                                              |
| `line`       | obligatoire pour `debug_text` | texte avec des marqueurs `{name}`    | aucun     | La ligne F3 ajoutée. Permise seulement sur `debug_text`, et obligatoire là                                                                                     |
| `side`       | non                           | `left` ou `right`                    | `left`    | La colonne F3 où va la ligne. Seulement pour `debug_text`                                                                                                      |
| `color`      | non                           | couleur hexadécimale                 | `#000000` | La couleur de la boîte. Seulement pour `block_highlight`                                                                                                       |
| `alpha`      | non                           | nombre de 0 à 1                      | `0.4`     | Le niveau de transparence de la boîte. Seulement pour `block_highlight`                                                                                        |
| `script`     | non                           | texte                                | aucun     | JavaScript en ligne à exécuter, voir [Scripts client](#scripts-client). Pas avec `scriptFile`                                                                  |
| `scriptFile` | non                           | chemin                               | aucun     | Un chemin sous `scripts/` dans le même espace de noms, se terminant par `.js`                                                                                  |
| `key`        | `key_press` obligatoire       | id de touche                         | aucun     | La touche écoutée par l'entrée, comme `mypack:board`. Seulement pour `key_press`                                                                               |
| `class`      | `client_event` obligatoire    | texte                                | aucun     | Le nom complet de la classe d'événement à écouter, comme dans un `mod_event`. Seulement pour `client_event`                                                    |
| `bus`        | non                           | `forge`                              | `forge`   | Le bus d'événements sur lequel la classe est postée. Seul `forge` est accepté : tout autre bus est consigné et l'entrée ignorée. Seulement pour `client_event` |
| `subclasses` | non                           | booléen                              | `false`   | `true` fait aussi tourner l'entrée pour chaque classe d'événement qui hérite de `class`. Seulement pour `client_event`                                         |

Une entrée est refusée dès qu'elle contient une clé `when` que le client ne peut pas lire, et le journal nomme la clé : `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, et les clés d'équipe, de score et de régime. Une telle entrée est consignée ainsi : `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Les autres clés `when` s'utilisent comme sur le serveur. Une entrée dont le `when` contient un `script` est aussi refusée : `a client event cannot use a when script, ignoring the entry`.

#### Scripts client

Une entrée client avec `script` ou `scriptFile` l'exécute sur le thread client à chaque fois que l'événement se déclenche, après que le `filter` et le `when` de l'entrée sont passés. Le script reçoit l'objet [rdpl du client](#lobjet-rdpl-du-client), `player` (aussi `null` là où c'est indiqué) et les valeurs de son type :

| Type                                                           | Le script reçoit aussi                                                                                                                                                         | Un résultat `"cancel"`                                                             |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Rien de plus. `client_start` et `client_logout` n'ont pas de joueur, donc `player` vaut `null`                                                                                 | Ignore le `show`, le `hide` et le `sound` propres à l'entrée                       |
| `tooltip`                                                      | `item` (la pile), `lines` (les lignes de l'info-bulle, sous forme de liste que le script modifie sur place), `advanced` (vrai avec F3+H activé). `filter.item` choisit l'objet | Rien                                                                               |
| `screen_open`                                                  | `screen` (le nom simple de la classe du nouvel écran, comme `InventoryScreen`) et `title` (le texte renvoyé par `getTitle()` de l'écran, qui peut être vide)                   | L'écran ne s'ouvre pas, et les entrées suivantes ne tournent pas                   |
| `key_press`                                                    | `key` (l'id de la touche)                                                                                                                                                      | Ignore le `show`, le `hide` et le `sound` propres à l'entrée                       |
| `debug_text`                                                   | `left` et `right`, les listes de lignes que le pack ajoute aux colonnes F3. Elles ne contiennent que les lignes du pack, les lignes `line` en premier, y compris avec BetterF3 | Rien                                                                               |
| `block_highlight`                                              | `pos` et `state` du bloc regardé                                                                                                                                               | Masque la boîte. Sans cela, la boîte que l'entrée dessinerait de toute façon reste |
| `client_event`                                                 | `event`, l'objet événement. L'entrée est ignorée tant qu'il n'y a pas de joueur                                                                                                | Annule l'événement quand il peut l'être                                            |

Un script d'une entrée avec `show`, `hide` ou `sound` tourne en premier, et ces actions suivent, sauf s'il a renvoyé `"cancel"`.

#### Scripts HUD

Une partie de type `script` d'un fichier HUD se dessine avec du code. Le `show` de la rangée décide toujours si elle s'affiche, et une partie `script` ne prend aucune place dans la rangée.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

Une partie `script` prend `script` ou `scriptFile`. Une entrée `hud_draw` dans `scripts/client` est refusée au chargement. Le script reçoit `width` et `height` (la taille de l'écran) et `draw`, qui ne fonctionne que pendant cette exécution et provoque une erreur de script après elle :

| Appel                                                    | Ce qu'il dessine                                                        |
| -------------------------------------------------------- | ----------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | Le texte à cet endroit, dans une couleur hexadécimale                   |
| `draw.bar(x, y, width, height, value, max, color, back)` | Une barre remplie de `value` sur `max` dans `color`, sur un fond `back` |
| `draw.icon(texture, x, y, width, height)`                | L'image d'un chemin de texture, `namespace:path`                        |
| `draw.item(item, x, y)`                                  | L'objet de cet id, 16 pixels                                            |
| `draw.rect(x, y, width, height, color, alpha)`           | Un rectangle plein, avec `alpha` de 0 à 1                               |

Les appels se font dans l'ordre, donc un appel ultérieur dessine par-dessus un précédent. `x` et `y` sont des pixels depuis le coin haut gauche de l'écran, et non depuis l'`anchor` du fichier.

### Scripts de registre

`data/<namespace>/scripts/registries/*.json`

Le nom du fichier est à votre choix. RDPL lit chaque fichier JSON du dossier, et les entrées de plusieurs fichiers s'appliquent toutes. Un script de registre ajoute des objets à l'un des registres intégrés du jeu pendant son chargement, ce qu'un pack ne peut pas faire autrement. Il faut que la catégorie `content` ait `load` activé et `vanillaClients` désactivé, comme pour les blocs et les objets.

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("mypack:script_food", new Item(new Properties().food(food)));
```

| Clé          | Requis        | Valeur          | Défaut | Rôle                                                                                                                                     |
| ------------ | ------------- | --------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `registry`   | oui           | nom de registre | aucun  | Le registre auquel ajouter, comme `minecraft:item` ou `minecraft:block`. Seuls les registres intégrés du jeu peuvent recevoir des ajouts |
| `script`     | l'un des deux | texte           | aucun  | JavaScript inline à exécuter                                                                                                             |
| `scriptFile` | l'un des deux | chemin          | aucun  | Un chemin sous `scripts/` dans le même espace de noms, se terminant par `.js`                                                            |

Le script s'exécute une fois, quand ce registre s'ouvre à l'enregistrement, après que chaque mod a enregistré les siens. Il reçoit deux choses :

- `registry` a une seule méthode, `register(name, object)`, qui ajoute `object` sous `name`.
- `java(className)` renvoie une classe Java par son nom complet, pour que le script puisse construire l'objet. Tous les types de script le reçoivent, pas seulement les scripts de registre. Une classe qui n'existe pas fait échouer le script avec `The class <name> was not found`.

Le script ne reçoit pas `rdpl`, car aucun monde n'existe encore.

`register` journalise un message et ignore l'objet, et le script continue, dans ces cas :

- l'objet n'est pas le genre que contient le registre : `is not a <type>, not registering it`
- le nom n'est pas un id valide : `could not be registered: not a valid name`
- le nom n'est pas dans l'espace de noms du pack : `is not in the pack namespace <namespace>, not registering it`
- le nom est déjà pris : `is already registered in <registry>, skipping it`
- le registre lui-même refuse l'objet : `could not be registered`

Une réussite est journalisée par `Script <name> registered <id> in <registry>`.

RDPL journalise l'entrée et l'ignore dans ces cas :

- `registry` manque : `needs a registry`
- l'entrée n'a pas de script : `needs script or scriptFile`
- les scripts ne peuvent pas ajouter à ce registre : `the registry '<name>' is not a registry that scripts can add to, ignoring it`
- aucun mod ne fournit le registre : `no mod provides the registry '<name>', ignoring it`

Un script qui échoue ou dépasse la limite de temps est désactivé jusqu'au prochain rechargement.

Un objet enregistré de cette façon n'a que ce que le script lui a donné. Un bloc ou un objet a toujours besoin de son propre modèle, de sa texture et de ses entrées de langue.

### Scripts dans toute définition

Beaucoup de définitions acceptent un script à côté de leur clé de fonction, avec toujours les mêmes quatre clés de script :

- `script` : le script sous forme de texte, écrit directement dans le fichier.
- `scriptFile` : le chemin d'un fichier `.js` sous `scripts/`, par exemple `"scriptFile": "scripts/greet.js"`. Donnez `script` ou `scriptFile`, pas les deux.
- `args` : un objet de valeurs que le script lit comme `args`. Un même script peut servir à plusieurs entrées, chacune avec ses propres valeurs.
- `include` : une liste de chemins `.js` exécutés en premier, dans la même portée, pour que leurs fonctions soient disponibles dans le script. Un fichier introuvable journalise `Script <id> not found` une seule fois.

Les clés se présentent sous deux formes. Dans la forme objet, une clé qui prend un identifiant de fonction accepte aussi un objet avec `runs` et les clés de script :

```json
{
  "wins": {
    "runs": "mypack:give_reward",
    "scriptFile": "scripts/reward.js",
    "args": { "tier": 2 },
    "include": ["scripts/common.js"]
  }
}
```

Dans la forme à plat, l'objet porte déjà sa clé de fonction, `runs` (pour l'expiration d'une porte, `function`), et les quatre clés de script se placent à côté dans ce même objet :

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Emplacement                    | Clés                                                | Forme  |
| ------------------------------ | --------------------------------------------------- | ------ |
| Dialogue                       | `opens`, `closes`                                   | Objet  |
| Ordre de travail               | `wins`                                              | Objet  |
| Réglages de modèle de monde    | `pregenRuns`, `resetRuns`                           | Objet  |
| Raid                           | `starts`, `onWave`, `wins`, `loses`                 | Objet  |
| Équipe                         | `leadRuns`                                          | Objet  |
| Résultat de jeu de société     | `wins`, `loses`, `draws`                            | Objet  |
| Paquet, une entrée par carte   | `runs`                                              | Objet  |
| Exposition                     | `onClear`, et le `onEnter` d'un niveau              | Objet  |
| Réaction de fluide             | `function`                                          | Objet  |
| Règle de zone                  | `enter`, `leave`                                    | Objet  |
| Feu d'artifice                 | `detonate`                                          | Objet  |
| Fichier de rang de mob         | `runs`                                              | À plat |
| Fichier de règle de dégâts     | `runs`                                              | À plat |
| Fichier d'échange d'apparition | `runs`                                              | À plat |
| Fichier de planification       | `runs`                                              | À plat |
| Palier de variété alimentaire  | `runs`                                              | À plat |
| Entrée de phase d'entité       | `runs` et `leaveRuns`, un seul script pour les deux | À plat |
| Carte                          | `runs`                                              | À plat |
| Réponse de dialogue            | `runs`                                              | À plat |
| Règle de butin de bloc         | `runs`                                              | À plat |
| Entrée de butin de mob         | `runs`                                              | À plat |
| Expiration de porte            | `function`, dans `onExpire`                         | À plat |
| Commande de pack               | `runs`                                              | À plat |

Quand une fonction et un script sont tous deux donnés, la fonction s'exécute d'abord, puis le script. Une carte, une réponse de dialogue et l'expiration d'une porte font exception : là, le script s'exécute en premier, et s'il renvoie `"cancel"`, la fonction ne s'exécute pas.

Un `when` d'une carte, d'une porte, d'une zone, d'une règle de fabrication, d'un début ou d'une réponse de dialogue, d'une règle de butin de bloc, d'un butin de mob ou du butin d'un joueur accepte aussi un membre `script`, à côté de ses clés JSON. Le script renvoie vrai ou faux, et la condition ne tient que lorsqu'il renvoie vrai. Pour un butin de mob, `when` juge le mob, que le script voit comme `entity`.

Un script qui renvoie `"cancel"` annule l'événement là où son déclencheur peut être annulé : une règle de dégâts (aucun dégât), l'expiration d'une porte (le joueur reste pour le reste de ce séjour), une carte, une réponse de dialogue (refusée, et le nœud est affiché à nouveau), un script de butin de bloc ou de mob (les butins sont effacés), et une règle de fabrication (la fabrication est refusée).

Un script qui échoue ne change rien, si bien qu'un script cassé ne casse jamais la définition qui l'entoure. Chaque échec journalise une erreur avec la trace de pile du script, jusqu'à la limite `errorLogLimit` réglée dans la config du mod ; au-delà, les erreurs du script ne sont plus journalisées jusqu'au prochain rechargement. Un rechargement vide ensemble `memory`, les fonctions planifiées et les scripts compilés.

### Où vont les fichiers de script

Tout ce qui concerne les scripts se trouve dans le dossier `scripts/` du pack. Les entrées d'événement vont dans `scripts/events/`. Un fichier `.js` peut se trouver n'importe où sous `scripts/`, et il est désigné par son chemin dans le pack : ainsi `"scriptFile": "scripts/trophy_altar.js"` lit `<namespace>/scripts/trophy_altar.js`.

Ces éléments nomment aussi un script avec `script` ou `scriptFile`, de la même façon :

- un objet (voir [Objets](03-blocks-and-items-1.md#objets))
- un fichier de réécriture de recettes (voir [Échanges de recettes](04-crafting-loot-and-trade.md#échanges-de-recettes))
- une commande du pack (voir [Commandes de pack](11-reference.md#commandes-de-pack))

Un script d'objet s'exécute sur le serveur quand un joueur fait un clic droit avec l'objet. Il reçoit `rdpl`, `item` (la pile dans cette main) et `hand` (la chaîne `MAIN_HAND` ou `OFF_HAND`). Un résultat `"cancel"` ne fait que sauter le `cooldown` de l'objet. Le clic droit lui-même n'est pas annulé.

Un script de commande reçoit `rdpl`, `sender` (voir [Commandes de pack](11-reference.md#commandes-de-pack) pour ses méthodes) et une variable pour chaque argument.

Les entrées de script client vont dans `scripts/client/`, et leurs fichiers `.js` se trouvent sous `scripts/` comme les autres, désignés par `scriptFile` de la même façon. Elles sont lues par le client, et non par le serveur, et font partie des [Événements client](#événements-client). Un fichier HUD peut aussi nommer un script pour une partie, voir [Scripts HUD](#scripts-hud). F3+T les recharge : il réanalyse les packs, vide les scripts compilés, les compteurs d'échecs, la `memory()` du client et les fonctions planifiées, puis relit les fichiers.

### L'objet rdpl

Un script atteint le jeu par `rdpl`. Ses membres :

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Membre                                               | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                             | Le joueur, ou `null` quand l'événement n'en a pas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `level`                                              | Le monde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `runCommand(command)`                                | Exécute une commande en tant que le joueur, ou au point d'apparition du monde quand il n'y en a pas, au niveau de permission 2. Renvoie vrai en cas de succès                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `give(item, count)`                                  | Donne au joueur un nombre d'un objet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `actionbar(text)`                                    | Affiche un texte dans la barre d'action du joueur. Sans joueur, ne fait rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `cooldown(item, time)`                               | Met l'objet en recharge pour le joueur, pendant ce temps : un nombre de ticks, ou un texte comme `"500ms"` ou `"1.5s"` (voir `schedule`). Ne fait rien sans joueur. Un objet inconnu, ou un temps qui n'est ni un nombre ni un tel texte, lève une erreur de script, avec ou sans joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `card(id, "key=value", ...)`                         | Affiche une carte au joueur, avec ses arguments. Renvoie faux pour un id de carte inconnu ou quand il n'y a pas de joueur, vrai sinon. Un argument qui n'est pas `key=value` est ignoré                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `schedule(time, function)`                           | Exécute la fonction après ce temps, et jamais moins d'un tick plus tard. Le temps est un nombre de ticks, ou un texte d'un nombre suivi de `ms` ou `s`, comme `"500ms"` ou `"0.3s"`, qui peut être décimal. Un texte compte 20 ticks par seconde et arrondit au supérieur : `"3s"` vaut 60 ticks, `"500ms"` vaut 10, `"0.3s"` vaut 6 et `"1ms"` vaut 1. Tout autre texte, comme `"junk"`, lève une erreur de script, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, et rien n'est planifié. 1000 fonctions au plus peuvent attendre à la fois ; les suivantes sont écartées. Un rechargement ou un arrêt du serveur vide la file. Une fonction planifiée par un événement avec un joueur est écartée si ce joueur est déconnecté à l'échéance                                                                                                                                                                       |
| `data()`, `data(player)`, `teamData(name)`           | Un stockage sauvegardé avec `get`, `set`, `has` et `remove`. Contient du texte, des nombres, des booléens (vrai/faux), des objets, des tableaux, des piles d'objets et des compounds NBT, et est gardé dans la sauvegarde du monde. `data()` est celui du monde, `data(player)` celui du joueur, `teamData(name)` celui d'une équipe. `data()` et `teamData` renvoient `null` quand le monde n'a pas de stockage. `data(player)` lève une erreur de script quand il n'y a pas de joueur. `get` renvoie un objet ou un tableau sous forme de copie neuve, donc modifiez-le puis appelez `set` à nouveau pour garder le changement ; une pile revient comme pile d'objet. `set` lève une erreur de script, nomme la clé et garde l'ancienne valeur quand la valeur contient une fonction ou tout autre objet Java, un objet avec la clé `rdpl_type`, un objet qui se contient lui-même, plus de 16 niveaux d'imbrication, ou plus de 64 Ko une fois sauvegardé. Un nombre est sauvegardé comme nombre, jamais comme octet |
| `stack(item, count)`, `stack(saved)`                 | Fabrique une pile d'objets à partir d'un id comme `minecraft:diamond` et d'un nombre, ou à partir d'un compound de pile d'objets sauvegardé, comme un compound NBT rangé avec `data()`. Un objet inconnu, un nombre inférieur à 1 ou un compound sauvegardé vide lève une erreur de script. Il n'existe pas de `stack(item, count, meta)` sur cette version, car les objets n'ont pas de métadonnées : nommez l'objet lui-même, comme `minecraft:white_wool`. La pile a toutes les méthodes d'une pile d'objet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `clearData(scope)`                                   | Vide un stockage sauvegardé. La portée est `"world"`, `"player"` pour le joueur pour qui le script tourne, ou `"team:<name>"`. Toute autre portée lève une erreur de script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `sync(name, value)`                                  | Définit une valeur synchronisée pour le joueur, ou pour le monde quand l'événement n'a pas de joueur. La valeur est un texte, un nombre ou vrai/faux. Renvoie vrai quand elle est définie, et faux quand les règles la refusent, ce que le journal indique. Toute autre valeur lève une erreur de script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `syncTo(player, name, value)`                        | La même chose pour un autre joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `syncAll(name, value)`                               | La même chose pour le monde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `unsync(name)`                                       | Supprime la valeur du joueur, ou celle du monde quand l'événement n'a pas de joueur. Renvoie vrai quand il y en avait une                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `synced(name)`                                       | Lit une valeur synchronisée : celle du joueur, puis celle du monde, puis la valeur par défaut. Quand l'événement n'a pas de joueur, ne vérifie que la valeur du monde, puis la valeur par défaut. Renvoie `null` quand aucune n'est définie                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | Vérifie, ajoute ou retire un stage : un stage GameStages ou un tag sur le joueur, selon le fournisseur de stages du pack (voir [Options du pack](02-how-packs-work.md#options-de-pack)). Sans joueur, `hasStage` renvoie faux et les deux autres ne font rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `score(objective)`, `setScore(objective, value)`     | Lit ou fixe le score du joueur sur un objectif du tableau des scores. Sans joueur, `score` renvoie 0 et `setScore` ne fait rien. `setScore` lève une erreur de script pour un objectif inconnu, avec ou sans joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hasAdvancement(id)`                                 | Vrai quand le joueur a obtenu le progrès                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.scan(player, match)`                          | Compte les objets correspondants dans l'inventaire du joueur et dans les boîtes de shulker qu'il contient. `match` est un id d'objet, une forme `#`, ou une fonction qui reçoit chaque pile                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.scanAt(x, y, z, match)`                       | Idem, pour un bloc de conteneur à cette position                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `world.capability(x, y, z, type)`                    | Le gestionnaire du bloc à cette position pour `"items"`, `"fluids"` ou `"energy"`. Il interroge d'abord le bloc sans face, puis chacune des six faces. `"items"` fonctionne aussi pour tout bloc d'inventaire simple. Renvoie `null` quand le chunk n'est pas chargé, que le bloc n'a pas ce gestionnaire, ou que `type` est autre chose                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.placeStructure(template, x, y, z)`            | Place un modèle de structure à la position. Renvoie faux quand ce modèle n'existe pas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.summon(id, x, y, z, nbt)`                     | Fait apparaître une entité à la position, avec un NBT facultatif. Un NBT incorrect lève une erreur de script (`Bad entity NBT`). Renvoie faux quand l'entité n'a pas pu être créée. Avec un NBT vide, un mob reçoit aussi la même mise en place d'apparition que la commande `/summon`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `run(kind, id, args)`                                | Lance une carte, un dialogue, une porte, une commande, une manche ou une zone pour le joueur. `args` est un objet de paires `key` et `value` que reçoit une carte ; les autres types l'ignorent. Renvoie faux, et journalise pourquoi, quand le pack ne tient pas cet id ou qu'un joueur est nécessaire et manque. Tout autre type journalise `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `loot(table)`                                        | Tire la table de butin portant cet id, comme `minecraft:chests/simple_dungeon`, à la position du joueur (le point d'apparition du monde sans joueur), et renvoie les piles sous forme de liste                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `def(kind, id)`                                      | La définition chargée en JSON d'un type donné, comme `cards` ou `dialogs`, en lecture seule. L'objet est figé, donc modifiez une copie. Donne `undefined`, et journalise pourquoi, pour un type inconnu, un fichier absent ou invalide, ou quand aucun script ne tourne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `emit(name, values)`                                 | Déclenche l'événement de script `pack:<name>` pour les entrées de `scripts/events` qui le nomment, avec `values` comme liaisons. Renvoie vrai quand l'une d'elles annule, faux sinon                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

#### L'objet rdpl du client

Un script client reçoit un `rdpl` plus réduit. Les membres serveur `data`, `runCommand`, `give`, `summon` et `sync`, et le reste du tableau ci-dessus, n'existent pas là, et en appeler un est une erreur de script qui le nomme.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
```

| Membre                              | Rôle                                                                                                                                                                                    |
| ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | Le joueur du client et son monde, en lecture seule. `player` vaut `null` pour `client_start` et `client_logout`                                                                         |
| `synced(name)`                      | La valeur synchronisée envoyée à ce client par le serveur, ou `null` quand aucune n'est définie                                                                                         |
| `memory()`                          | Une table gardée pour tout le client, partagée par tous les scripts client. Un rechargement et la sortie d'un monde la vident                                                           |
| `keyDown(key)`                      | Vrai tant que cette touche est maintenue, par le nom qu'utilise un fichier de touches, comme `key.keyboard.left.shift`. Un nom inconnu donne faux                                       |
| `actionbar(text)`                   | Affiche un texte dans la barre d'action                                                                                                                                                 |
| `toast(title, text)`                | Affiche une notification avec ce titre et ce texte                                                                                                                                      |
| `sound(id)`                         | Joue l'événement sonore à plein volume et hauteur normale. Un id non enregistré est consigné et ne joue rien                                                                            |
| `send(name, values)`                | Envoie un message au serveur, voir [Messages d'un client](#messages-dun-client)                                                                                                         |
| `schedule(ticks, function)`         | Exécute la fonction après ce nombre de ticks client, et jamais moins de 1. Accepte les mêmes temps que le `schedule` du serveur. Un rechargement et la sortie d'un monde vident la file |
| `implement(interfaceName, methods)` | Le même que côté serveur, pour une classe Java qui attend un écouteur. L'appel tourne sur le thread client, sous la limite de 5 ms                                                      |

`java(className)` existe aussi, comme côté serveur. Les appels de dessin ne sont pas sur `rdpl` : un script HUD les reçoit sous `draw`, voir [Scripts HUD](#scripts-hud).

### Ce qu'un script peut atteindre

Un script d'événement, un script d'objet et une fonction planifiée reçoivent ceci, en plus de `java` :

- l'objet `rdpl`
- les valeurs que fournit l'événement (voir le tableau des types d'événements)
- ce que renvoient les méthodes de ces objets

Tout script reçoit `java(className)`, quel que soit son type. Il renvoie la classe portant ce nom complet, comme `net.minecraft.world.item.Item`, pour que le script puisse appeler ses méthodes statiques ou construire un objet avec `new`. N'importe quelle classe du classpath du jeu peut être demandée ainsi, sans liste d'autorisation, et aucune classe n'est refusée, `java.lang.Runtime` et les objets de réflexion compris. Si la classe n'est pas encore chargée, l'appel la charge et l'initialise. Un nom qui n'est pas une classe fait échouer le script avec `The class <name> was not found`. Une classe qui a besoin d'une classe absente de ce côté, comme un serveur qui utilise une classe dont les méthodes nomment des types client seulement, fait échouer le script avec `The class <name> cannot be used on this side`, en nommant la classe manquante, et le serveur continue de tourner. `Packages` n'existe dans aucun script.

`rdpl.implement(interfaceName, methods)` renvoie un objet Java qui implémente l'interface portant ce nom complet, pour qu'un script puisse donner un écouteur à une classe Java qui en attend un. `methods` est un objet dont les propriétés de fonction sont les méthodes de l'interface, comme `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Un appel dans l'objet exécute la fonction correspondante sur le thread du serveur, sous la même limite de temps et le même budget de ticks que toute autre exécution de script. Les arguments arrivent à la fonction comme valeurs de script, et son résultat est converti au type de retour de la méthode. Une méthode que l'objet n'a pas exécute la méthode par défaut de l'interface quand elle en a une, et sinon renvoie la valeur zéro de son type de retour (0, false ou null) et écrit une ligne dans le journal. `equals`, `hashCode` et `toString` agissent sur l'objet lui-même. Un appel depuis un thread autre que le thread du serveur ne lance pas le script, renvoie la valeur zéro et écrit une ligne dans le journal. Une fonction qui lève une erreur est journalisée comme tout échec de script, et l'appel renvoie la valeur zéro.

### Limites

- Une exécution s'arrête après 50 ms, et l'erreur du journal nomme le script. Le moteur vérifie l'horloge toutes les 10000 instructions, si bien qu'une exécution peut dépasser un peu la limite.
- Un `try`/`catch` ne peut pas garder une exécution en vie au-delà de cette limite.
- Les erreurs sont journalisées avec le chemin du script dans le pack. Elles ne font jamais planter le jeu.
- `every` et les filtres sont vérifiés avant qu'un script ne s'exécute, si bien qu'une entrée qui ne correspond pas coûte presque rien.
- Les scripts sont compilés une fois et gardés en cache jusqu'à `/rdplserver reload`.
- Un script client s'arrête après 5 ms par exécution. Il n'a aucun réglage pour cela, et la même vérification d'horloge toutes les 10000 instructions s'applique, donc il peut dépasser un peu la limite.
- Un script qui échoue ou dépasse la limite de temps trois fois de suite est désactivé jusqu'au prochain rechargement. Une exécution réussie remet le compte à zéro, et les échecs comptent contre le script : un script `tooltip` qui échoue à chaque survol est donc désactivé après trois survols. Côté serveur, `disableOnError` décide quels types font cela.
- Un script client désactivé, ou en échec, est seulement consigné dans `logs/rdpl.log` du dossier de lancement du client. Personne n'est prévenu dans le chat.
- Un message envoyé avec `rdpl.send` fait au plus 2048 octets de JSON, sous un nom d'au plus 96 caractères, et le serveur en accepte un par joueur tous les `every` ticks. Voir [Messages d'un client](#messages-dun-client).

Ces limites se règlent dans la catégorie `scripts` du fichier de configuration :

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  }
}
```

| Réglage                 | Type                                   | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                         |
| ----------------------- | -------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | liste de types d'événements, ou `none` | vide    | Les types qui désactivent un script jusqu'au prochain rechargement quand il échoue ou dure trop longtemps. Vide garde la valeur par défaut : tous les types sauf `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` et `player_login`. `none` ne désactive aucun script. Une liste remplace l'ensemble par défaut |
| `errorLogLimit`         | entier, `0` pour aucune limite         | `0`     | Combien d'erreurs le journal nomme pour un script. À la limite, une ligne indique que le script en a journalisé autant, et ses erreurs suivantes ne sont plus journalisées jusqu'au prochain rechargement                                                                                                                                    |
| `timeLimitMs`           | millisecondes, au moins 1              | `50`    | Combien de temps une exécution de script peut durer avant d'être arrêtée                                                                                                                                                                                                                                                                     |
| `tickBudgetMs`          | millisecondes, `0` pour aucune limite  | `0`     | Le maximum que tous les scripts réunis peuvent utiliser dans un tick du serveur. Une exécution de script qui devrait démarrer après cela attend le tick suivant, et les fonctions planifiées arrivées à échéance attendent dans la file                                                                                                      |
| `maxScheduledPerScript` | entier, `0` pour aucune limite         | `0`     | Combien de fonctions planifiées un script peut avoir en attente à la fois. Les suivantes sont abandonnées                                                                                                                                                                                                                                    |
| `respectClaims`         | `true` ou `false`                      | `false` | `true` : `placeStructure`, `summon`, la forme avec position de `capability` et de `scanAt` refusent un emplacement situé dans un claim où le joueur du script ne peut pas construire. Sans joueur, tout claim est refusé. `false` ignore les claims                                                                                          |

## La couche de contrôle

*contrôle*

Tout ce qui arrête ou modifie la génération est regroupé, et chaque groupe a une clé dans la catégorie `control` de la configuration, avec trois valeurs :

| Valeur    | Signification                                                       |
| --------- | ------------------------------------------------------------------- |
| `default` | Le pack décide. Les valeurs par défaut du mod comblent le reste     |
| `global`  | Les réglages du pack sont ignorés, valeurs par défaut du mod        |
| `off`     | Le groupe est entièrement désactivé et aucun pack ne peut l'activer |

Les groupes sont `ores`, `generators`, `biomes`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` et `server`.

Les réglages se résolvent selon **section de biome → modèle de monde → défaut**. La configuration décide seulement qui l'emporte ; les réglages eux-mêmes vont dans le bloc `settings` d'un modèle de monde. Les versions plus anciennes les lisent aussi dans la configuration : une valeur laissée là est ignorée, alors déplacez-la dans un modèle de monde :

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "monsterCap": 40,
    "flatBedrock": true,
    "worldGameMode": "creative",
    "oreWhitelist": ["minecraft", "mypack"],
    "pregenOnNewWorld": 63
  }
}
```

Avec le contrôle d'un groupe sur `default`, ces valeurs l'emportent, sur `global` elles sont ignorées et les valeurs par défaut du mod s'appliquent, et sur `off` le groupe entier ne fait rien, quoi que dise n'importe quel pack. Une clé qu'un modèle nomme et que rien ne lit est signalée une fois dans le journal, de même qu'une clé d'une section `biomes` qui n'est pas un réglage de village.

Le fichier de configuration est `config/resourcedatapackloader-common.toml`. Chaque clé ci-dessous marquée **configuration uniquement** y porte le même nom, sous sa catégorie, et une liste s'écrit comme la liste TOML qu'utilise le format de configuration du jeu.

## Ce que fait chaque groupe

*contrôle*

Chaque réglage ci-dessous est lu via son groupe, c'est donc la clé `control` du groupe qui décide si la valeur d'un pack est lue. Un réglage qu'un pack peut définir apparaît dans le bloc `settings` d'un modèle de monde sous le même nom ; un réglage marqué **configuration uniquement** n'est lu que dans la configuration, et un pack qui l'écrit est averti et ignoré.

### Minerais

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "logBlockedOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectDrops": false,
    "prospectSlow": 2,
    "prospectWear": 2,
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "blockOreDimensionsAreBlacklist": false
  }
}
```

`control.ores` décide de ce groupe. Blocage de la génération des minerais par mod et par type de minerai.

| Réglage                          | Type               | Défaut          | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| -------------------------------- | ------------------ | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockOres`                      | booléen            | `false`         | `true` : empêche tous les mods, et Minecraft lui-même, de générer des minerais. Seuls les mods listés dans oreWhitelist génèrent encore. Un minerai est une feature placée construite sur la feature de minerai ou de minerai dispersé du jeu, celles pour lesquelles la 1.12.2 levait son événement de minerai, ce qui couvre les minerais de Minecraft et de la plupart des mods, la terre, le gravier et les variétés de pierre. Les entrées de worldgen propres à un pack ne sont jamais bloquées, ni par ce réglage ni par oreTypes. `false` : aucun minerai n'est bloqué |
| `logBlockedOres`                 | booléen            | `true`          | `true` : journalise la première fois que chaque mod et chaque type de minerai est refoulé. `false` : rien n'est journalisé                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `oreWhitelist`                   | liste d'ids de mod | `["minecraft"]` | Les mods encore autorisés à générer des minerais tant que `blockOres` vaut `true`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `prospectItems`                  | liste              | vide            | Objets qui prospectent les entrées de worldgen en forme de filon quand un joueur accroupi casse un bloc avec l'un d'eux, sous la forme objet=entrée\|entrée[,rayon en chunks] ou objet=*[,rayon], p. ex. minecraft:compass=iron_vein\|coal_seam ou mypack:rod=*,12. Le relevé donne le nom du minerai et un point cardinal                                                                                                                                                                                                                                                     |
| `prospectItemsAreBlacklist`      | booléen            | `false`         | `true` : la liste de chaque objet désigne les entrées qu'il ne lit pas. `false` : la liste de chaque objet désigne les entrées qu'il lit                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `prospectDrops`                  | booléen            | `false`         | `true` : un bloc cassé en mode prospection lâche quand même son butin et donne de l'expérience. `false` : l'échantillon est consommé                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `prospectSlow`                   | entier, 1 à 100    | `2`             | Combien de fois plus longtemps un joueur accroupi tenant un objet étiqueté met à casser un bloc. `1` est la vitesse normale                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `prospectWear`                   | entier, 2 à 1000   | `2`             | Combien de fois l'usure normale coûte une casse de prospection à l'outil. `2`, le double, est le minimum autorisé, et un objet sans durabilité ne paie rien                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `oreTypes`                       | liste              | vide            | Types de minerais concernés, quel que soit celui qui les génère et ce que dit la liste blanche. Types connus : COAL, IRON, COPPER, GOLD, REDSTONE, DIAMOND, LAPIS, EMERALD, QUARTZ, DIRT, GRAVEL, DIORITE, GRANITE, ANDESITE, TUFF, CLAY, SILVERFISH, CUSTOM pour tout autre minerai                                                                                                                                                                                                                                                                                           |
| `oreTypesAreBlacklist`           | booléen            | `true`          | `true` : les types de `oreTypes` sont ceux qui sont bloqués. `false` : seuls ces types sont générés                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `blockOreDimensions`             | liste              | vide            | Les dimensions auxquelles s'applique le blocage des minerais, vide signifiant toutes. Une dimension hors du périmètre n'est pas touchée du tout, si bien que les minerais d'un autre mod s'y génèrent alors que l'Overworld reste bloqué                                                                                                                                                                                                                                                                                                                                       |
| `blockOreDimensionsAreBlacklist` | booléen            | `false`         | `true` : les dimensions listées sont celles qu'on laisse tranquilles. `false` : seules les dimensions listées sont touchées                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

### Biomes

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedBiomes": true,
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:badlands", "minecraft:wooded_badlands"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": ["minecraft:overworld"],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

`control.biomes` décide de ce groupe. Blocage des biomes par mod et par nom, et ce qui les remplace.

| Réglage                            | Type               | Défaut                    | Rôle                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------------------------- | ------------------ | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `logBlockedBiomes`                 | booléen            | `true`                    | `true` : journalise un décompte par mod des biomes bloqués. `false` : rien n'est journalisé                                                                                                                                                                                                                                                                                                      |
| `blockBiomes`                      | booléen            | `false`                   | `true` : empêche tous les biomes de se générer, sauf ceux des mods listés dans biomeWhitelist. Les biomes bloqués deviennent le biome du vide, ou ce que désignent les rôles et le repli du modèle de monde. Bloquer tous les biomes alors que le modèle de monde est vide, sans rôles et avec un défaut vide, fait des voidWorldDimensions un monde du vide. `false` : aucun biome n'est bloqué |
| `biomeWhitelist`                   | liste d'ids de mod | `["minecraft"]`           | Les mods dont les biomes se génèrent encore tant que `blockBiomes` est `true`. Un biome de pack utilise le namespace du pack                                                                                                                                                                                                                                                                     |
| `biomeNames`                       | liste              | vide                      | Biomes concernés, par id comme minecraft:birch_forest ou par le nom qu'affiche le jeu, comme Birch Forest. En liste noire, ils sont bloqués quel que soit leur propriétaire. En liste blanche, un biome listé a quand même besoin que son mod figure dans biomeWhitelist tant que blockBiomes est `true`                                                                                         |
| `biomeNamesAreBlacklist`           | booléen            | `true`                    | `true` : les noms de `biomeNames` sont bloqués. `false` : seuls ces noms sont générés                                                                                                                                                                                                                                                                                                            |
| `blockBiomeDimensions`             | liste              | `["minecraft:overworld"]` | Les dimensions auxquelles s'applique le blocage des biomes. Vide signifie toutes                                                                                                                                                                                                                                                                                                                 |
| `blockBiomeDimensionsAreBlacklist` | booléen            | `false`                   | `true` : le blocage saute les dimensions listées. `false` : il ne s'applique qu'à elles                                                                                                                                                                                                                                                                                                          |

`biomeNames`, `biomeWhitelist` et `flatBedrockBiomes` acceptent aussi des entrées à motif et combinées, à côté des noms simples. Ceci bloque le badlands et chaque biome dont le nom de registre finit par `ocean`, ainsi que chaque biome dont le nom contient `ocean` et qui est soit l'océan profond, soit l'océan froid :

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:badlands",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["minecraft:deep_ocean", "minecraft:cold_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Entrée                 | Correspond à                                                                                                                                                                |
| ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"name"`               | Un nom courant ou un nom de registre complet, quelle que soit la casse                                                                                                      |
| `"#tag"`               | Les biomes d'un tag de biome comme `#minecraft:is_ocean`, ou un mot de type de biome comme `#ocean`. Pas dans `biomeWhitelist`                                              |
| `{"regex": "<motif>"}` | Les biomes dont le nom de registre complet, comme `minecraft:deep_ocean`, correspond à tout le motif. Dans `biomeWhitelist`, l'entrée teste le biome et non l'id de son mod |
| `{"and": [<entrées>]}` | Les biomes auxquels correspondent toutes les entrées incluses                                                                                                               |
| `{"or": [<entrées>]}`  | Les biomes auxquels correspond au moins une des entrées incluses                                                                                                            |

Une entrée dans `and` ou `or` est un nom simple ou un autre objet. Un motif qui n'est pas une expression régulière valide est signalé dans le journal avec le fichier, la liste et le motif, et son entrée est ignorée. Un motif qui ne correspond à aucun biome enregistré est lui aussi signalé. Voir la page de référence pour le tableau complet.

#### Fonctionnalités et lacs par biome

*ce que fait chaque groupe*

**Une entrée de biome peut retirer des fonctionnalités du monde et ajouter un lac.** L'objet `biomes` dans `settings` prend une entrée par biome, nommée par son id ou par un nom courant. `remove_features` liste les fonctionnalités qui cessent d'être générées dans les biomes que l'entrée nomme. `lakes` ajoute dans ces biomes un lac du bloc choisi.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:trees_plains", "minecraft:flower_plains"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      }
    }
  }
}
```

| Clé               | Type          | Défaut | Rôle                                                                                                                                                                                                                                                              |
| ----------------- | ------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | liste d'ids   | aucun  | Fonctionnalités placées dont la génération est annulée dans les biomes que l'entrée nomme, par id comme `minecraft:trees_plains`. Un id qu'aucune fonctionnalité placée du jeu, d'un mod ou d'un pack ne reconnaît est signalé une fois dans le journal et ignoré |
| `lakes`           | objet         | aucun  | Ajoute un lac de `block` dans les biomes que l'entrée nomme, comme une fonctionnalité placée à part. Un lac de lave se trouve sous terre, un lac de tout autre bloc en surface                                                                                    |
| `lakes.block`     | id de bloc    | aucun  | Le bloc dont le lac est rempli, `minecraft:water`, `minecraft:lava` ou tout autre bloc. Obligatoire                                                                                                                                                               |
| `lakes.chance`    | nombre entier | `4`    | Un chunk sur ce nombre reçoit un lac. `1` donne un lac dans chaque chunk. Une valeur qui n'est pas un nombre entier de 1 ou plus est signalée dans le journal, et `4` est utilisé                                                                                 |

### Générateurs

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": ["minecraft:overworld"],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mymod=ores", "sky_island=structures"],
    "logBlockedGenerators": true
  }
}
```

`control.generators` décide de ce groupe. Blocage de la génération du monde par d'autres mods, par mod et par ce qu'elle produit. Un générateur est une feature placée, propriété du namespace de son id ; les features de Minecraft, celles de ce mod et les entrées de worldgen d'un pack ne sont jamais bloquées.

| Réglage                                | Type                                    | Défaut                    | Rôle                                                                                                                                                                                                                                                                                                              |
| -------------------------------------- | --------------------------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | booléen                                 | `false`                   | `true` : empêche tous les mods de générer via leurs propres features placées, c'est ainsi que les mods ajoutent îles de slime, cristaux de grotte et autres. Seuls les mods listés dans generatorWhitelist génèrent encore. `false` : aucun générateur n'est bloqué                                               |
| `generatorWhitelist`                   | liste d'ids de mod                      | `["minecraft"]`           | Les mods encore autorisés à générer tant que `blockWorldGenerators` est `true`                                                                                                                                                                                                                                    |
| `blockedGenerators`                    | liste d'ids de mod ou de fragments d'id | vide                      | Générateurs individuels bloqués d'office, quoi que dise la liste blanche, par id de mod ou par fragment d'id de feature placée                                                                                                                                                                                    |
| `blockGeneratorDimensions`             | liste                                   | `["minecraft:overworld"]` | Les dimensions auxquelles s'applique le blocage des générateurs. Vide signifie toutes                                                                                                                                                                                                                             |
| `blockGeneratorDimensionsAreBlacklist` | booléen                                 | `false`                   | `true` : le blocage saute les dimensions listées. `false` : il ne s'applique qu'à elles                                                                                                                                                                                                                           |
| `generatorTypes`                       | liste                                   | vide                      | Types concernés, quel que soit le propriétaire du générateur et ce que dit la liste blanche : `ores`, `structures`, `flora`, `lakes`, `terrain`, ou `unknown` pour ceux que rien n'a reconnus. Le type vient de mots de l'id de la feature, donc `crystal_ore` est du minerai et `slime_island` est une structure |
| `generatorTypesAreBlacklist`           | booléen                                 | `true`                    | `true` : les types de `generatorTypes` sont ceux qui sont bloqués. `false` : seuls ces types sont générés                                                                                                                                                                                                         |
| `generatorTypeMap`                     | liste de `pattern=type`                 | vide                      | Types pour les générateurs que l'id ne décrit pas, le motif étant un id de mod ou un fragment d'id de feature, p. ex. mymod=ores. Les entrées associées sont vérifiées avant les mots intégrés, elles corrigent donc aussi un cas que les mots lisent à tort                                                      |
| `logBlockedGenerators`                 | booléen                                 | `true`                    | `true` : journalise chaque générateur avec le type qui lui a été attribué la première fois qu'il est bloqué. `/rdplserver generators` affiche les totaux cumulés par mod et par type. `false` : rien n'est journalisé                                                                                             |

### Remplacements

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": ["minecraft:andesite=minecraft:stone", "minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]"],
    "blockReplacementDimensions": ["minecraft:overworld"],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": -64,
    "blockReplacementMaxHeight": 128,
    "blockReplacementKey": "cleanup_v1",
    "logBlockReplacements": true
  }
}
```

`control.replacements` décide de ce groupe. Remplacement de blocs dans des chunks qui existent déjà.

| Réglage                                  | Type                 | Défaut  | Rôle                                                                                                                                                                                                                                                                                |
| ---------------------------------------- | -------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | liste                | vide    | Blocs échangés dans les chunks à leur chargement, écrits sous la forme bloc=bloc avec un état facultatif de chaque côté, comme minecraft:andesite=minecraft:stone ou minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]. Chaque chunk est traité une fois, les nouveaux compris |
| `blockReplacementDimensions`             | liste                | vide    | Les dimensions auxquelles cela s'applique. Vide signifie toutes                                                                                                                                                                                                                     |
| `blockReplacementDimensionsAreBlacklist` | booléen              | `false` | `true` : le remplacement saute les dimensions listées. `false` : il ne s'applique qu'à elles                                                                                                                                                                                        |
| `blockReplacementMinHeight`              | entier, -2032 à 2031 | `-64`   | Le y le plus bas examiné                                                                                                                                                                                                                                                            |
| `blockReplacementMaxHeight`              | entier, -2032 à 2031 | `319`   | Le y le plus haut examiné                                                                                                                                                                                                                                                           |
| `blockReplacementKey`                    | texte                | `0000`  | Changez-la et chaque chunk repasse par le remplacement                                                                                                                                                                                                                              |
| `logBlockReplacements`                   | booléen              | `true`  | `true` : journalise la première fois que chaque remplacement est effectué, et un total quand un monde est rattrapé. `false` : rien n'est journalisé                                                                                                                                 |

### Villages et villes

*ce que fait chaque groupe*

`control.villages` décide de ce groupe. Les rues de villes et de villages qu'un pack trace : leur forme, leur habillage, ponts, tunnels, rails, parcelles et place.

#### Routes de village

*villages et villes*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stone_bricks",
    "villagePathExtraWidth": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageCitySpacing": 4,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathMinimumWidth": 0,
    "villagePathFlatRun": 6,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageLayout": "mypack:downtown",
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:smooth_stone_slab",
    "villagePathSidewalkBlock": "minecraft:stone_bricks",
    "villagePathSidewalkWidth": 2,
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:player_head",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathIntersects": ["mypack:crosswalk"]
  }
}
```

**Mélanger des blocs.** Certains réglages de bloc acceptent un mélange au lieu d'un seul bloc : des blocs séparés par des virgules, chacun suivi d'une espace et d'un poids, comme dans `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`. Un bloc sans poids compte une fois. Chaque bloc posé tire au sort dans le mélange à partir de la graine du monde et de son emplacement, si bien qu'un même monde construit toujours le même motif. Les réglages qui acceptent un mélange sont `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` et `villageSewerMossBlock`. Tout autre réglage de bloc utilise partout le premier bloc d'un mélange.

| Réglage                    | Type                   | Défaut                 | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| -------------------------- | ---------------------- | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | texte                  | vide                   | La surface de la route quand terrainAdaptation trace les routes de ville. Vide : garde le bloc que le biome utiliserait, grès sur le sable, terre cuite sur les badlands, chemin de terre sur la terre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathExtraWidth`    | entier, 0 ou plus      | `0`                    | Blocs de largeur de route supplémentaires de chaque côté au-delà des 3 habituels, quand terrainAdaptation trace les routes. Élargit les rues elles-mêmes, si bien que les blocs entre elles s'écartent des routes larges                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageBlockSizes`        | liste de `size=weight` | vide                   | Profondeur des îlots entre les rues parallèles d'une ville, tirée une fois par quartier d'après la position de sa place. Vide : dimensionne chaque îlot d'après la plus grande parcelle que le pack fournit                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villageCitySpacing`       | entier, 0 à 256        | `16`                   | Espacement entre les quartiers de ville semés, en quartiers dimensionnés d'après les parcelles (deux fois la plus grande parcelle, plus une place et une rue de chaque côté, arrondi à 16 blocs, 96 au minimum) : un quartier dans chaque carré de cette taille porte une ville, et à 1 chaque quartier en est une, une place avec le puits en son centre et des rues qui en partent et rejoignent celles du quartier suivant. 0 n'en sème aucune. Quand le pack ne le définit pas, `structureSpacing` villages=chunks le définit, 9 chunks au minimum. Un carré fonde sa ville sur son quartier le plus plat, avec au plus 10 blocs de dénivelé, dans un biome de village (`structureBiomes` villages= les choisit), et pas là où un manoir de la forêt pourrait apparaître ; `structureSeparation`, `structureMinDistanceFromSpawn` et `structureMost` villages= tiennent les villes à l'écart comme ils tenaient les villages, et `structureAt` villages=x,z ne fonde des villes que là où il les épingle. Une ville ne s'étend que sur les quartiers à portée de son premier puits dont le sol monte de 6 blocs au plus et reste au-dessus du niveau de l'eau, et une ville de deux parcelles et puits ou moins n'est pas construite |
| `villagePathAlleyBlock`    | bloc                   | vide                   | La surface d'une ruelle, une route trop étroite pour porter des lignes et des trottoirs. Une ruelle passe entre les trottoirs des rues qu'elle rencontre et n'en porte aucun en propre, et aucun passage piéton n'est peint là où elle rejoint une rue. Vide : trace les ruelles avec le bloc de route                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathAlleyChance`   | entier, 0 ou plus      | `0`                    | La probabilité en pourcentage qu'une rue soit tracée en ruelle plutôt qu'à sa pleine largeur. 0 ne trace aucune ruelle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathMinimumWidth`  | entier, 0 ou plus      | `0`                    | La rue la plus étroite autorisée. Une rue qui serait tracée plus étroite que cela n'est pas tracée du tout, et le quartier s'organise autour du vide. 0 ne refuse jamais                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathFlatRun`       | entier, 0 ou plus      | `6`                    | Les rues gardent chaque pente au moins ce nombre de blocs avant de changer de niveau, ancrées aux coordonnées du monde pour que les tronçons concordent d'un morceau à l'autre. 0 ou 1 laisse une rue changer de niveau à chaque bloc                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePlotsLeast`        | entier, 0 ou plus      | `0`                    | Le nombre de parcelles jusqu'auquel une ville grandit : des quartiers sont ajoutés anneau par anneau autour de son centre jusqu'à en contenir au moins autant, sans jamais dépasser villagePlotsMost. 0 ne trace que le quartier central                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePlotsMost`         | entier, 0 ou plus      | `0`                    | Le plus grand nombre de parcelles qu'une ville peut contenir : la croissance s'arrête avant le quartier qui le dépasserait et aucun quartier n'en accueille davantage, et un quartier qui l'atteint omet les ruelles que ne borde aucune parcelle. 0 ne fixe aucun plafond                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePlotsBackRow`      | booléen                | `true`                 | `true` : une fois le village grandi, une deuxième passe place une parcelle juste derrière chaque parcelle qui donne sur une rue, tournée vers elle, avec le même tirage et le même test d'espace, si bien que l'intérieur d'un îlot entre deux rues est construit plutôt que laissé nu. `false` : l'intérieur d'un îlot entre deux rues est laissé nu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villageTieStreets`        | booléen                | `true`                 | `true` : un quartier qui ne peut pas prolonger ses rues jusqu'au village existant reçoit une rue de liaison droite tracée jusqu'à la rue la plus proche avec laquelle il s'aligne. `false` : un tel quartier est démonté                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageLayout`            | texte                  | vide                   | Un plan de ville tracé à la place du plan du quartier, nommé comme mypack:downtown et lu dans le dossier citymaps de ce pack. Vide : planifie le quartier comme d'habitude                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathCenterBlock`   | bloc                   | vide                   | Une ligne centrale au milieu de la route. Vide : n'en trace aucune                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathCenterDash`    | entier, 0 ou plus      | `0`                    | Met cette ligne en pointillés : N blocs de ligne, puis un de route. Ancrés aux coordonnées du monde, si bien que les tirets d'un tronçon de route se poursuivent dans le suivant. `0` la garde continue                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLineBlock`     | bloc                   | vide                   | Lignes de bord entre route et trottoir. Vide : n'en trace aucune                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathSidewalkBlock` | bloc                   | vide                   | Trottoirs, posés au niveau de la route à l'extérieur des lignes de bord. Vide : n'en pose aucun                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathSidewalkWidth` | entier, 0 ou plus      | `2`                    | La largeur de chaque trottoir, une fois `villagePathSidewalkBlock` défini                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathLampBlock`     | texte                  | `minecraft:oak_fence`  | Le bloc dont est construit un lampadaire le long d'une rue, empilé sur villagePathLampHeight de haut sur la bordure. Une rue ou une ruelle en porte un à chaque bout, un là où une autre rue la rejoint et un tous les 7 à 12 blocs entre les deux, sur son côté bas et sur l'autre seulement là où celui-ci n'a pas de place, et une impasse en borde son pourtour. Aucun ne se dresse sur un pont, dans un tunnel ni à moins de deux blocs d'une porte. Vide : ne dresse aucun lampadaire                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathLampHeight`    | entier, 1 ou plus      | `3`                    | Combien de blocs de haut s'élève le poteau avant sa tête                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathLampTopBlock`  | bloc                   | `minecraft:black_wool` | La tête au sommet du poteau. Vide : la laisse nue                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathLampSideBlock` | bloc                   | `minecraft:torch`      | La lumière accrochée de chaque côté de la tête, tournée vers l'extérieur. Vide : n'en accroche aucune                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathLampStructure` | texte                  | vide                   | Un fichier de structure placé comme lampadaire entier au lieu d'empiler les trois blocs de lampadaire, nommé `mypack:street_lamp` et lu dans le dossier `structures` de ce pack. Il est centré sur l'emplacement du lampadaire, sa couche la plus basse sur la bordure, et les blocs qu'il pose sont retenus pour que rien d'autre ne les écrase. Vide : empile les blocs                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villageWellStructure`     | liste                  | vide                   | Fichiers de structure placés comme pièce centrale de chaque place, une entrée pondérée par ligne écrite nom=poids comme mypack:plaza_spire=3, tirée une fois par place. Elle est centrée sur un carré de six blocs dégagé et pavé avec villagePathBlock, sa couche la plus basse sur ce sol. Vide, la part vide, ou une structure qui ne peut pas être chargée construit à la place le puits du jeu. Une entrée qui n'est pas écrite nom=poids est omise                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathDeadEnds`      | liste                  | vide                   | Comment une rue en cul-de-sac est fermée, une entrée par ligne, tirée par extrémité : sidewalk pave la rangée de l'extrémité avec le bloc de trottoir et barrier dresse villagePathBridgeBarrierBlock le long de celle-ci sur villagePathBridgeBarrierHeight de haut ; toute autre entrée est ignorée. Elles ne ferment qu'une extrémité qui n'a pas fait naître d'impasse en cul-de-sac, un style dont le bloc n'est pas défini sort du tirage, et une extrémité de ruelle n'accepte que barrier. Vide : laisse ces extrémités ouvertes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathIntersects`    | liste                  | vide                   | Motifs peints aux carrefours, nommés par clé de registre depuis le dossier `<namespace>/pathintersects/` d'un pack. Une entrée peint tous les carrefours de la même façon ; plusieurs sont choisies par carrefour selon leur poids                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

**Motifs de carrefour.** `villagePathIntersects` désigne des fichiers qu'un pack fournit, chacun étant une petite image de ce qu'il faut peindre là où des routes se rejoignent, dessinée en rangées de caractères uniques, un caractère par bloc.

`<namespace>/pathintersects/*.json`

Le chemin du fichier est la clé de registre du motif, que `villagePathIntersects` désigne ensuite.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Clé      | Valeur                            | Défaut            | Rôle                                                                                                                                                                                                                                                                                                            |
| -------- | --------------------------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | texte                             | le nom du fichier | Une étiquette pour le motif. Elle ne change rien à la façon dont il est peint                                                                                                                                                                                                                                   |
| `weight` | entier, 1 et plus                 | `1`               | Part des carrefours que ce motif remporte lorsque plusieurs sont listés                                                                                                                                                                                                                                         |
| `legend` | objet d'un caractère vers un bloc | aucun             | Les caractères que les rangées peuvent utiliser en plus des rôles ci-dessous. Un caractère qui est déjà un rôle est refusé avec une ligne de journal                                                                                                                                                            |
| `mouth`  | liste de textes                   | aucun             | Rangées peintes sur chaque approche, en dehors de la route qui croise. La première rangée est la plus proche du carrefour et les suivantes s'éloignent. Les caractères courent en travers de la route et se répètent là où une rangée est plus courte que la largeur de la route                                |
| `corner` | liste de textes                   | aucun             | Rangées peintes à l'intérieur du carrefour lui-même. La première rangée est la plus proche du bord de la route qui croise, et dans une rangée le premier caractère est le plus proche du bord de la route elle-même, en allant vers l'intérieur. Une cellule que l'image n'atteint pas est laissée telle quelle |

Cinq caractères sont des rôles et non des blocs, ils suivent donc ce dont la route est déjà habillée : `r` est la surface de la route, `l` la ligne de bord, `s` le trottoir, `.` laisse le bloc exactement comme il était, et `c` est réservé et peint la surface de la route. Un rôle dont le pack n'a jamais défini le bloc retombe sur la surface de la route, et tout autre caractère est cherché dans la `legend`, retombant lui aussi sur la surface de la route. Un motif sans `mouth` ni `corner` est écarté, avec une ligne de journal.

Le motif qu'obtient un carrefour est calculé à partir de la graine du monde et de la position du carrefour lui-même, de sorte qu'un même monde peint toujours les mêmes carrefours. Un motif n'est peint que là où trois rues ou plus se rejoignent, à un carrefour ou à la place d'un puits ; deux rues qui se rejoignent forment un simple coude.

#### Ponts et pontons de village

*villages et villes*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:oak_planks",
    "villagePathBridgeSidewalkBlock": "minecraft:oak_planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeDrop": 3,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:oak_planks",
    "villagePathBridgeFrameBlock": "minecraft:stone_bricks",
    "villagePathBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

| Réglage                          | Type              | Défaut                                     | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| -------------------------------- | ----------------- | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathSupportBlock`        | texte             | vide                                       | La surface elle-même là où le sol est de la roche nue, et les pontons et piliers sous une rue au-dessus de l'eau. Vide : garde le gravier vanilla, du grès dans les villes du désert                                                                                                                                                                                                                                                       |
| `villagePathBridgeBlock`         | texte             | vide                                       | Le bloc avec lequel une rue ou un ponton traverse l'eau. Vide : le tablier est en planches du bois du village : acacia dans un village de savane, épicéa dans un village de taïga, chêne ailleurs                                                                                                                                                                                                                                          |
| `villagePathBridgeSidewalkBlock` | bloc              | vide                                       | Le tablier du trottoir là où une route traverse l'eau. Vide : fait traverser le bloc de trottoir normal                                                                                                                                                                                                                                                                                                                                    |
| `villagePathBridgeBarrierBlock`  | bloc              | vide                                       | Barrières empilées le long des deux bords d'un tablier de pont. Aucune là où le tablier repose sur le sol. Vide : n'en construit aucune                                                                                                                                                                                                                                                                                                    |
| `villagePathBridgeBarrierHeight` | entier, 1 ou plus | `1`                                        | Combien de blocs de haut s'élèvent ces barrières                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathBridgeDrop`          | entier, 0 ou plus | `0`                                        | De combien le niveau d'une route doit s'élever au-dessus du sol pour que le vide sous elle soit enjambé plutôt que comblé en plein. `0` garde les routes au sol : elles ne franchissent que l'eau, rien d'autre. `3` est la règle que suit un viaduc ferroviaire. Cela déplace le niveau de la route, pas seulement l'habillage                                                                                                            |
| `villagePathVergeBlock`          | texte             | vide                                       | Le bloc dont est comblé le sol à côté d'une rue et sous une parcelle là où la ville doit créer du terrain : les rainures entre parcelles et le remblai jusqu'à une rue par-dessus un vide, qui est plutôt couvert de villagePathBridgeBlock là où la rue est un pont. Vide : suit le sol sur lequel il se trouve, sable, terre cuite, gravier ou terre avec de l'herbe dessus là où ce serait de la terre                                  |
| `villagePathVergeWaterBlock`     | bloc              | `minecraft:oak_planks`                     | Ce que devient ce remblai là où il se trouve au-dessus de l'eau, pour qu'un bas-côté avancé sur un lac ne soit pas une colonne de terre. Il habille aussi un seuil de pierre laissé au-dessus de l'eau                                                                                                                                                                                                                                     |
| `villagePathBridgeFrameBlock`    | bloc              | vide                                       | Un portique au-dessus d'un long pont : un poteau de chaque côté du tablier et une poutre en travers au sommet. Chaque portique porte un pilier jusqu'au sol sous le tablier, et aucun lampadaire n'est dressé sur la rangée où il se tient. Vide : n'en construit aucun                                                                                                                                                                    |
| `villagePathBridgeFrameTopBlock` | bloc              | vide                                       | La poutre en travers au sommet de ce portique. Vide : utilise `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                                                |
| `villagePathBridgeFrameHeight`   | entier, 1 ou plus | `4`                                        | Combien de blocs de hauteur libre le portique laisse au-dessus du tablier, la poutre se trouvant un bloc au-dessus                                                                                                                                                                                                                                                                                                                         |
| `villagePathBridgeFrameRun`      | entier, 1 ou plus | `24`                                       | À combien de rangées les portiques se dressent les uns des autres quand un pont est assez long pour en porter plusieurs. Ils sont répartis symétriquement autour du milieu du tronçon enjambé                                                                                                                                                                                                                                              |
| `villagePathBridgeFrameLeast`    | entier, 1 ou plus | `24`                                       | Le plus court tronçon enjambé qui reçoive un portique. Un pont plus court reste nu                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathPiers`               | liste             | vide                                       | Styles de ponton pour une rue qui se termine en cul-de-sac au-dessus de l'eau : la queue enjambée devient un ponton au lieu d'un pont vers nulle part. Les styles sont railed, pilings et boardwalk ; plusieurs entrées en tirent un par ponton. Vide : laisse une telle queue en simple pont                                                                                                                                              |
| `villagePathPierCargo`           | liste             | vide                                       | Cargaison posée le long de l'intérieur des garde-corps d'un ponton, sous forme d'entrées bloc=poids, bloc=poids,hauteur pour l'empiler, ou empty=poids pour la part laissée libre. Un bloc peut porter son état entre crochets, et un bloc avec une orientation se tourne vers le milieu du ponton. Une hauteur qui n'est pas de 1 à 8 donne un seul bloc. Chaque autre rangée tire la liste de chaque côté. Vide : laisse les pontons nus |
| `villagePathPierLoot`            | texte             | `resourcedatapackloader:chests/pier_cargo` | La table de butin dont sont remplis les blocs de cargaison dotés d'un inventaire, tirée la première fois que l'un d'eux est ouvert. Un pack peut remplacer la table intégrée en fournissant sa propre table de butin sous ce nom. Vide : les laisse vides                                                                                                                                                                                  |

#### Tunnels de village

*villages et villes*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathTunnelBlock": "minecraft:stone_bricks",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8
  }
}
```

| Réglage                       | Type              | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------------------------- | ----------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | texte             | vide   | Le bloc dont est revêtue une rue là où elle perce une colline au lieu de l'entailler : les parois de chaque côté du percement et la voûte au-dessus. Vide : ne perce aucun tunnel et laisse la rue grimper la colline                                                                                                                                                                                   |
| `villagePathTunnelDepth`      | entier, 1 ou plus | `10`   | Quelle épaisseur de terrain doit se trouver au-dessus de la surface de la route avant qu'un tronçon soit percé plutôt qu'entaillé. Une bosse enfouie à cette profondeur sur douze rangées ou plus est maintenue de niveau et percée, ses approches moins profondes étant entaillées ; une bosse plus courte est entaillée comme avant. Ne compte qu'une fois que `villagePathTunnelBlock` nomme un bloc |
| `villagePathTunnelLightBlock` | bloc              | vide   | Une lumière encastrée dans la voûte du tunnel le long de son axe. Vide : n'en éclaire aucune                                                                                                                                                                                                                                                                                                            |
| `villagePathTunnelLightRun`   | entier, 1 ou plus | `8`    | À combien de blocs de distance se trouvent ces lumières. Ancrées aux coordonnées du monde, si bien que les lumières d'un tronçon de route se poursuivent dans le suivant ; un tunnel trop court pour atteindre l'un de ces emplacements est éclairé une fois, en son milieu                                                                                                                             |

#### Égouts de village

*villages et villes*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSewerBlock": "minecraft:stone_bricks",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:chiseled_stone_bricks",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true
  }
}
```

| Réglage                    | Type              | Défaut            | Rôle                                                                                                                                                                                                                                                                                                                                                                                                             |
| -------------------------- | ----------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | nom de bloc       | vide              | Le bloc dont est revêtu un égout sous les rues et ruelles d'un village : son sol, ses deux parois et sa voûte. Vide : ne creuse aucun égout                                                                                                                                                                                                                                                                      |
| `villageSewerDepth`        | entier, 4 ou plus | `8`               | À quelle profondeur sous la surface propre d'une rue se trouve le sol de l'égout. L'égout suit la rue sous laquelle il passe, si bien qu'une rue qui monte porte un égout qui monte. Nécessite `villageSewerBlock`                                                                                                                                                                                               |
| `villageSewerHeight`       | entier, 2 ou plus | `3`               | Combien de blocs de hauteur libre se trouvent au-dessus du passage                                                                                                                                                                                                                                                                                                                                               |
| `villageSewerWidth`        | entier, 3 ou plus | `5`               | La largeur de l'égout, comptée en travers parois comprises. Un nombre pair est arrondi à l'impair supérieur pour que le canal garde le milieu                                                                                                                                                                                                                                                                    |
| `villageSewerWaterBlock`   | nom de bloc       | `minecraft:water` | Ce qui remplit le canal au milieu. Vide : laisse le canal à sec                                                                                                                                                                                                                                                                                                                                                  |
| `villageSewerWalkBlock`    | nom de bloc       | vide              | Le revêtement des passages de chaque côté du canal. Vide : marche sur le bloc de revêtement                                                                                                                                                                                                                                                                                                                      |
| `villageSewerLightBlock`   | nom de bloc       | vide              | Le bloc encastré dans la voûte au-dessus du canal comme lumière. Vide : n'en éclaire aucune                                                                                                                                                                                                                                                                                                                      |
| `villageSewerLightRun`     | entier, 1 ou plus | `8`               | À combien de blocs de distance se trouvent ces lumières. Ancrées aux coordonnées du monde, si bien que les lumières d'un tronçon de route se poursuivent dans le suivant                                                                                                                                                                                                                                         |
| `villageSewerLadderBlock`  | texte             | vide              | Le bloc par lequel on monte dans un puits de bouche d'égout, posé le long du puits depuis la rue jusqu'à la voûte de l'égout. Vide : laisse le puits ouvert                                                                                                                                                                                                                                                      |
| `villageSewerCoverBlock`   | nom de bloc       | vide              | Le bloc qui couvre une bouche d'égout, posé à fleur dans une rue est-ouest partout où une rue ou une ruelle la rejoint, et sur la place là où cette rue croise la boucle d'égout. Une trappe en bois est le choix habituel : une trappe en fer réagit à un signal de redstone et aucun joueur ne peut l'ouvrir à la main, ce qui lui ferme l'égout. Vide : laisse l'orifice du puits ouvert                      |
| `villageSewerMossBlock`    | nom de bloc       | vide              | Un second bloc mêlé ici et là au revêtement, de la pierre moussue parmi de la pierre ordinaire par exemple. Vide : revêt l'égout d'un seul bloc partout                                                                                                                                                                                                                                                          |
| `villageSewerMossChance`   | 0 à 100           | `25`              | Quel pourcentage des blocs de revêtement sort sous forme de ce second bloc. Tiré par position de bloc à partir de la graine du monde, si bien qu'un même égout sort toujours identique                                                                                                                                                                                                                           |
| `villageSewerVineBlock`    | nom de bloc       | vide              | Un bloc accroché ici et là à l'intérieur des parois de l'égout, des lianes par exemple. Il s'accroche à la paroi contre laquelle il se trouve. Vide : n'accroche rien                                                                                                                                                                                                                                            |
| `villageSewerVineChance`   | 0 à 100           | `20`              | Quel pourcentage des cellules à côté d'une paroi en porte. Tiré par position de bloc à partir de la graine du monde, si bien qu'un même égout est toujours garni de la même façon                                                                                                                                                                                                                                |
| `villageSewerWellEntrance` | booléen           | `true`            | `true` : une boucle d'égout sous l'anneau de la place autour du puits, que traverse l'égout de chaque rue, et une bouche d'égout sur la place qui descend vers la boucle de chaque côté où une rue est-ouest la croise, si bien que les égouts forment un seul système connecté avec une entrée au centre de la ville. `false` : l'égout de chaque rue s'arrête au puits et la place n'a aucun accès vers le bas |

**Égouts.** Nommer `villageSewerBlock` creuse un égout sous chaque rue et ruelle, à `villageSewerDepth` blocs sous la surface propre de cette rue. Ce n'est pas un réseau à part : il suit les rues, si bien que partout où elles vont l'égout va, qu'il monte là où elles montent, et que deux égouts se rejoignent sous un carrefour parce que les rues au-dessus d'eux se rejoignent ; là où une rue ou une ruelle se termine contre une autre, son égout continue sous celle-ci pour la rejoindre. Une impasse et un tronçon porté par un pont n'en portent aucun. La coupe est un sol revêtu, un canal au milieu rempli de `villageSewerWaterBlock`, un passage de chaque côté revêtu de `villageSewerWalkBlock`, `villageSewerHeight` blocs de hauteur libre et une voûte revêtue, `villageSewerWidth` de large en travers parois comprises, et `villageSewerLightBlock` encastre une lumière dans la voûte au-dessus du canal tous les `villageSewerLightRun` blocs. Là où un percement de métro traverse la profondeur de l'égout, sous la rue ou à côté, l'égout est muré en plein à cet endroit et les rails qui s'y trouvent sont laissés intacts. L'égout d'une rue s'arrête à la boucle autour du puits quand `villageSewerWellEntrance` est `true`, et au puits lui-même quand il est `false`. Un égout ne remonte jamais assez pour perturber la rue au-dessus de lui, et un tronçon sans place entre la rue et le plancher du monde est sauté plutôt que comprimé.

#### Voies ferrées de village

*villages et villes*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailSpacing": 48,
    "villageRailDirection": "ew",
    "villageRailWidth": 3,
    "villageRailBlock": "minecraft:rail",
    "villageRailTrackSeat": "auto",
    "villageRailBedBlock": "minecraft:gravel",
    "villageRailTieBlock": "minecraft:spruce_planks",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:powered_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailPowerRun": 16,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageRailSupportBlock": "minecraft:oak_log",
    "villageRailDeckBlock": "minecraft:oak_planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stone_bricks",
    "villageRailBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stone_bricks",
    "villageRailTunnelDepth": 6,
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8
  }
}
```

| Réglage                          | Type                 | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------------------------- | -------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | entier, 0 ou plus    | `0`    | Combien de lignes de chemin de fer traversent une ville, tracées avant toute rue pour que la ville se développe autour d'elles, chacune parcourant toute la longueur de la ville. Avec villageCitySpacing à 1, chaque quartier est une ville et porte la sienne. 0 n'en trace aucune                                                                                                                  |
| `villageRailSpacing`             | entier, 1 ou plus    | `48`   | Le moins de blocs de terrain dégagé entre le lit d'une ligne de chemin de fer et celui de la suivante de la même ville. 1 les pose à un bloc l'une de l'autre, ce qui permet à un pack de construire un faisceau de voies parallèles                                                                                                                                                                  |
| `villageRailDirection`           | texte                | `any`  | Dans quel sens courent les lignes : `ew` d'est en ouest, `ns` du nord au sud, `any` tire au sort par ville. `e`, `w`, `n` et `s` se lisent de la même façon                                                                                                                                                                                                                                           |
| `villageRailWidth`               | entier, 3 ou plus    | `3`    | La largeur minimale du lit de voie. `3` porte une voie au milieu et `5` en porte deux ; un lit auquel on demande plus de voies que cela n'en contient s'élargit pour les accueillir                                                                                                                                                                                                                   |
| `villageRailBlock`               | bloc                 | vide   | La voie. Vide : pose des rails vanilla, sur lesquels roulent les wagonnets ; tout autre bloc est posé tel quel                                                                                                                                                                                                                                                                                        |
| `villageRailTrackSeat`           | `auto`, `on` ou `in` | `auto` | Où repose la voie. `auto` pose un bloc de rail sur le lit et encastre tout autre bloc à fleur de la surface du lit ; `on` la pose toujours sur le lit ; `in` l'encastre toujours dans le lit. Une voie encastrée dans le lit est la façon dont un pack obtient un aspect de rail en blocs de fer ou en dalles plutôt qu'en rails de wagonnet, et un passage à niveau traverse alors le pavage à fleur |
| `villageRailBedBlock`            | bloc                 | vide   | Le lit sous la voie. Vide : pose du gravier                                                                                                                                                                                                                                                                                                                                                           |
| `villageRailTieBlock`            | texte                | vide   | La traverse posée en travers du lit toutes les villageRailTieRun rangées. Vide : pose des planches de chêne                                                                                                                                                                                                                                                                                           |
| `villageRailTieRun`              | entier, 1 ou plus    | `2`    | À combien de rangées les traverses sont espacées                                                                                                                                                                                                                                                                                                                                                      |
| `villageRailTracks`              | entier, 0 ou plus    | `0`    | Combien de voies porte un même lit, côte à côte et espacées de `villageRailTrackGap`. **Le lit s'élargit pour toutes les accueillir**, si bien que trois voies partagent un seul lit plutôt que de devenir trois lignes. `0` pose une voie sur un lit de moins de cinq de large et deux sur un lit plus large                                                                                         |
| `villageRailTrackGap`            | entier, 2 ou plus    | `2`    | De combien de blocs les voies d'un lit sont espacées, de centre à centre. `2`, le minimum autorisé, laisse un bloc de lit entre elles, ce qui les empêche de se courber l'une vers l'autre comme le font des rails qui se touchent                                                                                                                                                                    |
| `villageRailShoulderBlock`       | bloc                 | vide   | Habille les colonnes les plus extérieures du lit, un chemin d'entretien à côté de la voie et l'équivalent ferroviaire d'un trottoir de route. Vide : n'en pose aucun                                                                                                                                                                                                                                  |
| `villageRailShoulderWidth`       | entier, 0 ou plus    | `1`    | Combien de colonnes de large est cet accotement de chaque côté, ajoutées à l'extérieur de `villageRailWidth`. Nécessite `villageRailShoulderBlock`                                                                                                                                                                                                                                                    |
| `villageRailPowerBlock`          | bloc                 | vide   | La voie alimentée insérée dans la ligne toutes les `villageRailPowerRun` rangées. Vide : utilise un rail propulseur vanilla ; un bloc qui n'est pas un rail est simplement posé là                                                                                                                                                                                                                    |
| `villageRailPowerBase`           | bloc                 | vide   | Ce qui se trouve sous une voie alimentée pour l'alimenter. Vide : utilise un bloc de redstone                                                                                                                                                                                                                                                                                                         |
| `villageRailPowerRun`            | entier, 0 ou plus    | `0`    | Toutes les tant de rangées, un rail propulseur sur un bloc de redstone est inséré dans une voie de rails vanilla, pour qu'un wagonnet continue de rouler. `0` n'en alimente aucun, et toute voie autre que des rails vanilla l'ignore                                                                                                                                                                 |
| `villageRailClimb`               | entier, 1 ou plus    | `8`    | Combien de rangées la ligne court à niveau pour chaque bloc qu'elle monte ou descend. `1` la met en pente aussi raide qu'une route                                                                                                                                                                                                                                                                    |
| `villageRailTail`                | entier, 0 ou plus    | `48`   | Jusqu'où une ligne de chemin de fer se prolonge au-delà du dernier quartier de la ville, à chaque extrémité                                                                                                                                                                                                                                                                                           |
| `villageRailSupportBlock`        | texte                | vide   | Le bloc des poteaux sous un viaduc, là où la ligne passe au-dessus de l'eau ou d'un vide. Vide : utilise des bûches de chêne                                                                                                                                                                                                                                                                          |
| `villageRailDeckBlock`           | texte                | vide   | Le tablier sur lequel un viaduc porte le lit. Vide : utilise des planches de chêne                                                                                                                                                                                                                                                                                                                    |
| `villageRailBarrierBlock`        | bloc                 | vide   | Barrières le long des deux bords du tablier d'un viaduc. Vide : n'en dresse aucune                                                                                                                                                                                                                                                                                                                    |
| `villageRailBridgeFrameBlock`    | bloc                 | vide   | Un portique au-dessus d'un long viaduc : un poteau de chaque côté du tablier et une poutre en travers au sommet. Chaque rangée qui en porte un porte aussi ses poteaux d'appui jusqu'au lit. Vide : n'en construit aucun                                                                                                                                                                              |
| `villageRailBridgeFrameTopBlock` | bloc                 | vide   | La poutre en travers au sommet de ce portique. Vide : utilise `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                                                           |
| `villageRailBridgeFrameHeight`   | entier, 2 ou plus    | `4`    | Combien de blocs de hauteur libre le portique laisse au-dessus du tablier, la poutre se trouvant un bloc au-dessus                                                                                                                                                                                                                                                                                    |
| `villageRailBridgeFrameRun`      | entier, 2 ou plus    | `24`   | À combien de rangées les portiques se dressent les uns des autres quand un viaduc est assez long pour en porter plusieurs                                                                                                                                                                                                                                                                             |
| `villageRailBridgeFrameLeast`    | entier, 2 ou plus    | `24`   | Le plus court viaduc qui reçoive un portique. Un viaduc plus court reste nu                                                                                                                                                                                                                                                                                                                           |
| `villageRailTunnelBlock`         | texte                | vide   | Le bloc dont est revêtue une ligne de chemin de fer là où elle perce une colline au lieu de la gravir. Vide : ne perce aucun tunnel                                                                                                                                                                                                                                                                   |
| `villageRailTunnelDepth`         | entier, 1 ou plus    | `6`    | Quelle épaisseur de terrain doit se trouver au-dessus du lit avant qu'un tronçon soit percé plutôt qu'entaillé. Nécessite `villageRailTunnelBlock`                                                                                                                                                                                                                                                    |
| `villageRailTunnelLightBlock`    | bloc                 | vide   | Une lumière encastrée dans la voûte d'un tunnel ferroviaire le long de son axe. Vide : n'en éclaire aucune                                                                                                                                                                                                                                                                                            |
| `villageRailTunnelLightRun`      | entier, 1 ou plus    | `8`    | À combien de blocs de distance se trouvent ces lumières de tunnel, ancrées aux coordonnées du monde pour que les tronçons concordent                                                                                                                                                                                                                                                                  |

**Où passe une ligne.** Les lignes courent parallèlement, sur l'axe que nomme `villageRailDirection`, et sont espacées à partir du premier puits de la ville tour à tour, d'abord d'un côté puis de l'autre, chacune gardant au moins `villageRailSpacing` blocs de terrain entre son lit et celui de la ligne suivante. Un chemin de fer démarre à l'écart de la place et des parcelles qui l'entourent et se décale partout où il longerait une rue ; un métro démarre sur la rangée du puits et se décale sur la rue la plus proche dans la limite de `villageSubwaySpacing`, si bien qu'il passe sous une route. Une ligne est tracée avant les parcelles, donc aucune parcelle ne se dresse sur une voie ouverte, et elle parcourt toute la longueur de la ville et se prolonge de `villageRailTail` au-delà de son dernier quartier à chaque extrémité, s'arrêtant sept blocs avant toute autre ville sur son chemin. Chaque quartier qu'elle traverse trace son propre tronçon, que la ville s'y soit étendue ou non.

**Pente.** Un chemin de fer ne grimpe pas comme une rue. Son lit suit le sol lissé sur une longue distance et ne change de niveau que d'un bloc au plus toutes les `villageRailClimb` rangées ; un métro suit le sol à `villageSubwayDepth` en dessous, et une ligne qui ne peut tenir cette profondeur nulle part sur son tracé, avec les six blocs de place dont son revêtement a besoin au-dessus du plancher du monde, n'est pas tracée du tout. Là où le sol chute de plus de trois blocs, ou que l'eau le couvre, la ligne passe sur un viaduc : un tablier de `villageRailDeckBlock` avec la voie dessus ou dedans et sans traverses ni accotement, sur des poteaux `villageRailSupportBlock` sous les deux bords toutes les quatre rangées, chaque poteau descendant jusqu'au sol solide sur 24 blocs au plus. Là où le sol monte, la ligne est entaillée, ou percée avec `villageRailTunnelBlock` dès que le terrain au-dessus du lit atteint `villageRailTunnelDepth` d'épaisseur sur douze rangées ou plus ; le percement se poursuit tant qu'un bloc de terrain le couvre encore. Une tranchée ouverte avec de l'eau à moins de trois blocs est murée dans le revêtement du tunnel jusqu'à l'eau, et le sol à côté du lit est remblayé là où il s'affaisse. Quatre blocs sont gardés dégagés au-dessus du lit sur toute la ligne. Un viaduc reste à une seule hauteur d'un bout à l'autre, et le lit de chaque côté monte en rampe pour la rejoindre ; là où tenir un viaduc à niveau et la vitesse de montée sont en désaccord, le niveau l'emporte et la rampe à côté peut changer de niveau plus tôt que ne le dit `villageRailClimb`. Un viaduc de `villageRailBridgeFrameLeast` rangées ou plus porte des portiques dès que `villageRailBridgeFrameBlock` nomme un bloc, à `villageRailBridgeFrameRun` rangées d'écart et répartis symétriquement autour du milieu du viaduc, et chaque rangée qui en porte un en porte aussi les poteaux d'appui. Une rangée où une rue croise la ligne est laissée sans portique.

**Croisements.** Une rue croise une ligne en ligne droite. À un croisement, la ligne est maintenue à niveau en travers de la rue et une rangée au-delà de chaque côté, et c'est la rue qui est mise à la pente de la ligne, jamais l'inverse, en rampe vers ce niveau selon sa propre pente. Le pavage garde la surface et la voie le traverse un bloc plus haut, ou à fleur quand `villageRailTrackSeat` encastre la voie dans le lit, si bien qu'un wagonnet traverse la rue et un villageois traverse la voie. Une ligne percée sous une rue qui se trouve six blocs ou plus au-dessus d'elle n'est pas croisée du tout : la rue garde sa propre pente et passe par-dessus le tunnel. Cette hauteur est lue sur le sol de la rue lissé pour monter d'un bloc par rangée au plus, avant que tout croisement, puits ou chemin de fer ne le fixe.

**Seuils.** La marche devant chaque porte d'une parcelle est comblée de terre là où le sol s'affaisse, et une marche de pierre laissée au-dessus de l'eau est habillée de `villagePathVergeWaterBlock`.

**Voie.** Avec `villageRailBlock` vide, la voie est du rail vanilla orienté le long de la ligne, et `villageRailPowerRun` pose un rail propulseur, activé, sur un bloc de redstone toutes les tant de rangées pour qu'un wagonnet parcoure toute la ligne ; une voie encastrée dans le lit ne porte aucun rail propulseur. Un pack qui veut des blocs de fer, des barreaux ou autre chose les nomme à la place : un bloc doté d'un axe, une bûche par exemple, est orienté le long de la ligne, et tout autre est posé tel quel. Chaque bloc de rail, de métro, de station et d'égout peut porter son état entre crochets, et Mélanger des blocs plus haut nomme les réglages dont un mélange pondéré est tiré bloc par bloc.

#### Métros de village

*villages et villes*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:spruce_planks",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25
  }
}
```

| Réglage                         | Type              | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                             |
| ------------------------------- | ----------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | entier, 0 ou plus | `0`    | Combien de lignes de chemin de fer souterraines une ville creuse. 0 n'en creuse aucune et ne tire rien, la ville est donc tracée exactement comme elle le serait sans elles                                                                                                                                                                                      |
| `villageSubwayDepth`            | entier, 6 ou plus | `24`   | À quelle profondeur sous la surface se trouve le lit. La ligne est mise en pente d'après le sol au-dessus d'elle, elle suit donc le terrain à cette profondeur plutôt que de courir à niveau                                                                                                                                                                     |
| `villageSubwaySpacing`          | entier, 1 ou plus | `64`   | À quelle distance les lignes de métro d'une ville sont tenues les unes des autres                                                                                                                                                                                                                                                                                |
| `villageSubwayDirection`        | texte             | `any`  | Dans quel sens courent les lignes de métro : ew d'est en ouest, ns du nord au sud, ou any pour tirer au sort par ville                                                                                                                                                                                                                                           |
| `villageSubwayWidth`            | entier, 3 ou plus | `3`    | La largeur du lit, accotements non compris                                                                                                                                                                                                                                                                                                                       |
| `villageSubwayBlock`            | bloc              | vide   | Le bloc de voie. Vide : pose du rail vanilla                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayTrackSeat`        | texte             | `auto` | Si la voie repose sur le lit, dedans, ou `auto` pour laisser le bloc décider                                                                                                                                                                                                                                                                                     |
| `villageSubwayBedBlock`         | bloc              | vide   | Le bloc dont est fait le lit. Vide : utilise du gravier                                                                                                                                                                                                                                                                                                          |
| `villageSubwayTieBlock`         | bloc              | vide   | Le bloc posé en travers du lit comme traverses. Vide : utilise des planches                                                                                                                                                                                                                                                                                      |
| `villageSubwayTieRun`           | entier, 1 ou plus | `2`    | À combien de blocs les traverses sont espacées                                                                                                                                                                                                                                                                                                                   |
| `villageSubwayTracks`           | entier, 0 ou plus | `0`    | Combien de voies parallèles porte le lit. 0 en prend autant que la largeur le permet                                                                                                                                                                                                                                                                             |
| `villageSubwayTrackGap`         | entier, 2 ou plus | `2`    | À quelle distance les voies parallèles sont espacées                                                                                                                                                                                                                                                                                                             |
| `villageSubwayShoulderBlock`    | bloc              | vide   | Le bloc de chaque côté du lit. Vide : ne laisse aucun accotement                                                                                                                                                                                                                                                                                                 |
| `villageSubwayShoulderWidth`    | entier, 0 ou plus | `1`    | La largeur de cet accotement                                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayPowerBlock`       | bloc              | vide   | Le bloc de voie alimentée. Vide : utilise un rail propulseur vanilla                                                                                                                                                                                                                                                                                             |
| `villageSubwayPowerBase`        | bloc              | vide   | Le bloc posé sous une voie alimentée pour l'actionner. Vide : utilise un bloc de redstone                                                                                                                                                                                                                                                                        |
| `villageSubwayPowerRun`         | entier, 0 ou plus | `0`    | À combien de blocs les voies alimentées sont espacées. 0 n'en pose aucune                                                                                                                                                                                                                                                                                        |
| `villageSubwayTunnelBlock`      | texte             | vide   | Le bloc dont est revêtu le percement : les parois de chaque côté et la voûte au-dessus. Vide : creuse le percement et ses stations sans revêtement                                                                                                                                                                                                               |
| `villageSubwayTunnelLightBlock` | bloc              | vide   | Le bloc encastré dans la voûte du tunnel comme lumière. Vide : n'en éclaire aucune                                                                                                                                                                                                                                                                               |
| `villageSubwayTunnelLightRun`   | entier, 1 ou plus | `8`    | À combien de blocs de distance se trouvent ces lumières, ancrées aux coordonnées du monde pour que les tronçons concordent                                                                                                                                                                                                                                       |
| `villageSubwayClimb`            | entier, 1 ou plus | `8`    | Combien de blocs une ligne parcourt avant de pouvoir monter ou descendre d'un bloc                                                                                                                                                                                                                                                                               |
| `villageSubwayTail`             | entier, 0 ou plus | `48`   | Jusqu'où une ligne se prolonge au-delà des éléments propres à la ville avant de s'arrêter                                                                                                                                                                                                                                                                        |
| `villageSubwaySurfaces`         | entier, 0 à 100   | `25`   | La chance sur cent qu'une ligne de métro remonte à la surface à une extrémité et se poursuive de là comme un chemin de fer ordinaire, tunnel derrière elle et voie à ciel ouvert devant. La montée prend villageSubwayClimb rangées par bloc, si bien qu'une ligne profonde passe un long tronçon à remonter. 0 garde chaque métro enterré sur toute sa longueur |

**Remonter à la surface.** `villageSubwaySurfaces` est la chance sur cent qu'une ligne, au lieu de rester enterrée d'un bout à l'autre, remonte à la surface à une extrémité et se poursuive de là comme un chemin de fer ordinaire : tunnel derrière elle, voie à ciel ouvert devant. La montée obéit à `villageSubwayClimb`, un bloc par ce nombre de rangées, si bien qu'une ligne profonde de `villageSubwayDepth` consacre à la seule rampe un nombre de rangées égal à `villageSubwayDepth` fois `villageSubwayClimb` et a besoin d'un bon tronçon au-delà pour mériter ce nom ; une ligne sans place pour les deux reste simplement sous terre. La montée ne commence pas plus près que l'extrémité lointaine des rues sous lesquelles passe la ligne, si bien qu'elle émerge au-delà des rues de la ville plutôt qu'au travers, et une parcelle située sur le tronçon qui émerge lui cède la place. Les stations sont réservées une fois la montée décidée et se tiennent à l'écart de la rampe. Avec `villageSubwayTunnelBlock` vide, le percement, ses stations et ses escaliers sont creusés sans revêtement.

#### Stations de métro

*villages et villes*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:mossy_stone_bricks",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:oak_log",
    "villageSubwayBenchLength": 5,
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12
  }
}
```

| Réglage                      | Type              | Défaut                 | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ---------------------------- | ----------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | entier, 0 ou plus | `0`                    | Combien de blocs de long est une salle de station, centrée sur la rangée où la ligne passe au plus près du puits. 0 ne construit aucune station                                                                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayStationRun`    | entier, 0 ou plus | `0`                    | À combien de blocs d'écart se trouvent d'autres stations le long d'une ligne, après celle la plus proche du premier puits de la ville. 0 ne construit que celle du puits                                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayPlatformWidth` | entier, 0 ou plus | `3`                    | De combien la salle est élargie de chaque côté du lit pour former un quai                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villageSubwayPlatformBlock` | bloc              | vide                   | Le bloc dont est pavé le quai. Vide : le pave avec le revêtement du tunnel                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villageSubwayRailingBlock`  | bloc              | `minecraft:iron_bars`  | Le bloc posé en garde-corps autour de la tête de l'escalier d'une station là où il débouche sur la rue, pour que personne ne tombe dans le puits. Vide : laisse la tête sans garde-corps                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayBenchBlock`    | bloc              | `minecraft:oak_stairs` | L'assise des bancs posés sur le quai d'une station et à côté de la tête de son escalier. Un bloc d'escalier est tourné dos à la ligne et se lit comme un banc ; n'importe quel bloc convient. Vide : omet les bancs                                                                                                                                                                                                                                                                                                 |
| `villageSubwayBenchEndBlock` | bloc              | `minecraft:oak_log`    | Les accoudoirs à chaque bout d'un banc de station. Vide : laisse l'assise nue aux deux bouts                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villageSubwayBenchLength`   | entier, 0 à 32    | `5`                    | La longueur d'un banc de station, accoudoirs compris. `0` omet les bancs                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayStation`       | texte             | vide                   | Une structure du dossier structures d'un pack utilisée comme station : son puits, ses escaliers et son accès depuis la rue. Construisez-en une à la main dans un monde, enregistrez-la avec un bloc de structure et copiez le fichier dans le pack : ses cellules pleines sont posées et ses cellules d'air sont creusées, si bien que la forme est la construction et non sa description. Vide : ne construit aucune station, et un nom qui ne peut pas être chargé journalise une erreur et n'en construit aucune |
| `villageSubwayStationFoot`   | entier, 0 à 64    | `4`                    | Combien de couches au pied d'une construction de station sont posées une seule fois, avant la partie qui se répète. Le sol et la porte vers le quai s'y trouvent                                                                                                                                                                                                                                                                                                                                                    |
| `villageSubwayStationRepeat` | entier, 0 à 64    | `12`                   | Combien de couches d'une construction de station se répètent, si bien qu'une seule construction sert pour n'importe quelle profondeur : le puits s'allonge par copies entières de cette bande et le couloir absorbe le reste. Ce doit être un tour entier de l'escalier, sinon les volées ne se rejoindront pas. `0` n'allonge jamais la construction                                                                                                                                                               |

**Stations.** Une ligne de métro n'obtient de stations que si `villageSubwayStation` nomme une construction qui se charge : avec lui vide, il n'y a ni salle, ni escalier, ni accès, et un nom qui ne peut pas être chargé journalise une erreur et ne construit rien. Avec une construction nommée, une ligne obtient une station à la rangée du premier puits de la ville dès que `villageSubwayStationLength` et `villageSubwayPlatformWidth` sont définis, et d'autres tous les `villageSubwayStationRun` blocs le long de celle-ci. Chacune glisse jusqu'à 48 blocs dans un sens ou l'autre pour trouver un emplacement pour sa construction à côté d'une rue qui longe la ligne sur toute la longueur de cet emplacement, hors de toute rue, puits et place, et à au moins la longueur de la station plus sept d'une station déjà réservée ; une parcelle située sur cet emplacement lui cède la place, et une station sans un tel emplacement est omise. Une ligne qui ne garde aucune station n'ouvre aucune salle, elle n'en porte donc jamais une sans accès. La salle est maintenue à niveau sur sa longueur : le lit élargi de `villageSubwayPlatformWidth` de chaque côté, pavé de `villageSubwayPlatformBlock`, muré et couvert du revêtement du tunnel, éclairé par les `villageSubwayTunnelLightBlock` et `villageSubwayTunnelLightRun` propres au tunnel, et muré en travers du percement aux deux bouts. Depuis le quai, un couloir mène à la construction de la station, qui remonte jusqu'à la rue à côté de la route, jamais dessous ; la construction émerge à la pente de la rue la plus proche dans un rayon de huit blocs, la pente que cette rue garde au sol et non celle d'un tablier ou d'une rampe élevés au-dessus d'elle, ou à la hauteur du sol là où il n'y a pas de rue, et elle est omise quand la ville est construite là où cette hauteur est à moins de trois blocs au-dessus du quai, là où la construction ne peut pas effectuer la montée même agrandie, ou là où son couloir vers le quai dépasserait 32 blocs ; le journal dit lequel. Le sol entre cette rue et la construction est amené à la même hauteur, comblé là où il s'affaisse et dégagé au-dessus, si bien qu'on entre dans la station depuis la route. Un banc de `villageSubwayBenchBlock` avec des accoudoirs `villageSubwayBenchEndBlock`, long de `villageSubwayBenchLength`, se dresse sur le quai.

**Construire la station à la main.** `villageSubwayStation` nomme un fichier de structure utilisé comme station, c'est ainsi qu'un pack fournit une forme que quelqu'un a construite plutôt que décrite par des réglages. Construisez-la dans un monde, enregistrez-la avec un bloc de structure (d'une taille qui couvre toute la station, air compris, avec « Inclure les entités » activé), copiez le fichier du dossier `generated/<namespace>/structures/` du monde dans le dossier `<namespace>/structures/` du pack et placez-la avec le pack. Utilisez de l'air, et non du vide de structure, là où la station est ouverte : ses blocs sont posés tels que construits, les cellules d'éponge deviennent le revêtement du tunnel, ses cellules d'air sont creusées, et tout ce qui s'y trouve, un wagonnet ou un porte-armure, vient avec. Elle est implantée depuis le coin de l'emplacement de la station. Une seule construction sert pour n'importe quelle profondeur parce que son milieu se répète : `villageSubwayStationFoot` couches sont posées une fois en bas, portant le sol et la porte vers le quai, puis des copies entières des `villageSubwayStationRepeat` couches suivantes s'empilent jusqu'à ce que la construction atteigne la rue. Cette bande doit être un tour entier de l'escalier, sinon les volées ne se rejoindront pas là où deux copies se joignent. Un couloir de deux blocs de haut va de la porte au quai, revenant le long de la salle là où la descente est trop longue pour aller tout droit ; le terrain au-dessus de la tête de la construction est dégagé sur huit blocs de haut, un garde-corps en `villageSubwayRailingBlock` entoure l'ouverture au niveau de la rue et un banc se dresse à côté. Une construction qui ne peut pas être chargée ne construit aucune station nulle part et journalise une erreur ; une station que sa construction ne peut pas amener jusqu'à la rue est omise à la planification de la ville, sans salle, et journalise pourquoi. La construction porte sa propre ouverture sur la rue.

#### Liaisons ferroviaires

*villages et villes*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailLinks": true,
    "villageRailLinkLeast": 128,
    "villageRailLinkMost": 1024,
    "villageRailLinkBridgeMost": 96,
    "villageRailLinkTunnelMost": 192,
    "villageRailLinkStation": "both",
    "villageRailLinkStationLength": 16,
    "villageRailLinkPlatformWidth": 3,
    "villageRailLinkPlatformBlock": "minecraft:stone_bricks"
  }
}
```

| Réglage                        | Type              | Défaut  | Rôle                                                                                                                                                                                                                                                                 |
| ------------------------------ | ----------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | vrai/faux         | `false` | `true` : relie les villes voisines dont les premières lignes se font face de part et d'autre d'un raccord. Nécessite `villageRailLines`, ou `villageSubwayLines` sur un pack sans lignes de surface. `false` : aucun lien n'est fait de part et d'autre d'un raccord |
| `villageRailLinkLeast`         | entier, 0 ou plus | `128`   | La plus courte liaison posée, branche plus tronc plus branche, en blocs                                                                                                                                                                                              |
| `villageRailLinkMost`          | entier, 0 ou plus | `1024`  | La plus longue liaison posée, branche plus tronc plus branche, en blocs                                                                                                                                                                                              |
| `villageRailLinkBridgeMost`    | entier, 0 ou plus | `96`    | Le plus long pont qu'une liaison puisse exiger. Une liaison au-dessus d'une eau plus large ou d'un vide plus profond n'est pas posée                                                                                                                                 |
| `villageRailLinkTunnelMost`    | entier, 0 ou plus | `192`   | Le plus long tunnel qu'une liaison puisse exiger là où `villageRailTunnelBlock` perce des tunnels. Une liaison qui devrait percer plus loin n'est pas posée                                                                                                          |
| `villageRailLinkStation`       | texte             | `both`  | La station sur chaque branche juste avant le tronc : `both` pose un quai de chaque côté de la ligne, `one` un seul quai à gauche d'un train qui arrive au tronc, `none` n'en construit aucune                                                                        |
| `villageRailLinkStationLength` | entier, 0 ou plus | `16`    | Combien de rangées de long sont les quais de station. `0` ne construit aucune station                                                                                                                                                                                |
| `villageRailLinkPlatformWidth` | entier, 0 ou plus | `3`     | Combien de blocs de large est chaque quai                                                                                                                                                                                                                            |
| `villageRailLinkPlatformBlock` | bloc              | vide    | Le bloc dont les quais sont construits. Vide : utilise des briques de pierre                                                                                                                                                                                         |

**Ce qu'est une liaison.** Les liaisons ferroviaires relient les villes voisines en un seul réseau. Les villes sont fondées à raison d'une par cellule de la grille des villes (`villageCitySpacing`), et une liaison court le long du raccord entre deux cellules : la première ligne de chaque ville se prolonge au-delà de sa queue en branche, tout droit jusqu'au raccord, et rejoint à angle droit un tronc posé le long du raccord. Le tronc va d'une branche à l'autre et jamais au-delà. Elle nécessite `villageRailLines`, ou `villageSubwayLines` sur un pack sans lignes de surface, et sa valeur par défaut est `false`.

**Quelles villes sont reliées.** Deux villes ne sont reliées que si elles se trouvent dans des cellules voisines, que leurs premières lignes courent sur l'axe qui traverse le raccord entre elles, et que la liaison entière, mesurée de puits à puits le long de la voie, fait entre `villageRailLinkLeast` et `villageRailLinkMost` blocs. Chaque élément de la décision est calculé à partir de la graine et des deux sites de ville, si bien que le résultat est le même quelle que soit la ville ou le chunk créé en premier. Une liaison qui ne peut pas être construite entière n'est pas posée du tout, jamais à moitié construite : celle qui exigerait un pont ou un tunnel plus long que ne le permettent les réglages, dépasserait la bordure du monde, heurterait un manoir de la forêt, placerait deux villes plus près que ne l'autorise `structureSeparation`, ou amènerait une jonction trop près d'un angle des cellules. Un tronc n'est posé que vers une ville effectivement fondée : quand un plafond tel que `structureMost` arrête la voisine, ou qu'elle devient trop petite pour être gardée, ni l'une ni l'autre moitié du tronc ni la branche au-delà de la queue de la ville ne sont construites. Les villes épinglées sont reliées de la même façon, une par cellule ; une cellule qui contient deux épingles n'en relie aucune. Les autres villes restent à l'écart de la branche et du tronc d'une liaison en grandissant, comme elles restent à l'écart les unes des autres.

**Pente.** Les branches et les troncs sont des lignes de chemin de fer, mises en pente, enjambées, percées et croisées exactement comme une ligne de ville, avec `villageRailClimb` et les réglages de viaduc et de tunnel ci-dessus. Là où une branche rejoint le tronc, les deux sont à niveau, de même que la station à côté.

**La jonction.** Une branche ne rejoint que la voie proche du tronc. Cette voie est interrompue là où le milieu de la branche la rencontre, la voie gauche de la branche s'y courbe vers la gauche et sa voie droite vers la droite, et la voie lointaine continue tout droit. Avec deux voies, le tronc en haut et la branche qui arrive d'en bas :

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` est le lit de voie et `o` est la voie. Là où les deux branches arriveraient à quelques blocs l'une de l'autre, la première ligne de la seconde ville se décale pour s'aligner sur la première, et les deux se rejoignent plutôt en carrefour : chaque branche ne s'insère que dans sa propre voie proche exactement comme ci-dessus, les deux voies du tronc sont interrompues au centre de la branche, et aucun rail n'en croise un autre :

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Un tronc à voie unique n'a pas de seconde voie à donner à l'autre branche, si bien qu'une liaison dont les branches se rencontreraient de front sur une voie unique n'est pas posée. Avec une voie unique, la voie de la branche se courbe dans la voie du tronc vers la gauche, et la voie du tronc au-delà de cette courbe se termine contre elle. Les courbes sont posées avec leurs formes fixées, si bien que le rail vanilla tourne là où la jonction est dessinée et nulle part ailleurs.

**Stations.** Les dernières rangées d'une branche avant la jonction forment une station : des quais de `villageRailLinkPlatformBlock` à niveau avec le rail, bordés d'un garde-corps sur le bord extérieur avec `villageSubwayRailingBlock`, avec un banc de `villageSubwayBenchBlock` à mi-longueur de chaque quai.

**Métros.** Sur un pack avec uniquement des lignes de métro, la liaison porte la première ligne de métro d'une ville. La ligne sort du sol vers le tronc, avec une rampe longue de `villageSubwayDepth` fois `villageSubwayClimb` rangées, et atteint la station et la jonction en surface ; une ville de ce type ne se relie que d'un seul côté, celui de la liaison la plus courte, et le tronc est un chemin de fer de surface construit à partir des réglages `villageRail`. Là où une branche n'a pas la place pour cette rampe et sa station, le tronc descend plutôt vers le métro : toute la liaison, branches et tronc, reste sous terre à `villageSubwayDepth`, est construite à partir des réglages `villageSubway`, et se rejoint dans la même jonction sans station.

#### Décoration de village

*villages et villes*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Réglage               | Type           | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| --------------------- | -------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | liste          | vide   | Décoration semée le long des rues de la ville, sous forme de paires nom=poids nommant du worldgen d'un pack, mypack:street_flowers=2. Le nom empty est la part des emplacements laissés nus, et une entrée qui n'est pas écrite nom=poids est omise. Le bas-côté de chaque côté d'une rue tire la liste tous les villageDecorSpacing blocs, trois par défaut, sur le sol à cet endroit quelle que soit sa hauteur, mais pas dans un tunnel, ni sous une parcelle, ni sur une place, ni à moins de deux blocs d'une porte. Vide : ne sème rien |
| `villageDecorSpacing` | entier, 1 à 16 | `3`    | Le pas entre les emplacements de décoration le long de chaque côté d'une rue, en blocs. Borné de 1 à 16. Un modèle plus large que l'espacement peut empiéter sur son voisin                                                                                                                                                                                                                                                                                                                                                                   |

### Structures

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMost": ["villages=100"],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": ["temples=false"],
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureAt": ["villages=1000,-500"],
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"],
    "terrainAdaptation": true,
    "villagePieces": ["mypack:smithy", "minecraft:village/plains/houses/plains_small_house_1"],
    "villagePiecesAreBlacklist": true,
    "villageBlocks": ["minecraft:cobblestone=mypack:ruby_brick", "minecraft:cobblestone=minecraft:mossy_cobblestone,20", "minecraft:oak_planks=minecraft:sandstone,100,under=minecraft:sand"]
  }
}
```

`control.structures` décide de ce groupe : structures vanilla désactivées, leur espacement, leur séparation, leur distance au point d'apparition, leurs biomes, leurs apparitions de créatures, les emplacements imposés et l'adaptation du terrain.

| Réglage                         | Type                                           | Défaut                                                                     | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------------------- | ---------------------------------------------- | -------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | liste                                          | vide                                                                       | Distance à laquelle les structures vanilla sont semées, en chunks, sous forme d'entrées structure=chunks : les noms de la 1.12.2 temples, monuments, mansions, mineshafts, strongholds, netherbridges, endcities et villages, ou l'identifiant de n'importe quel ensemble de structures, comme pillager_outposts. Pour mineshafts, le nombre signifie un chunk sur autant ; pour strongholds, c'est la distance entre anneaux. Les forteresses du Nether gardent leur propre grille, que l'espacement netherbridges n'atteint pas                                                                                                                                                                                                                                                                                                                                                         |
| `structureSeparation`           | liste                                          | vide                                                                       | La distance minimale entre deux structures du même type, en chunks, sous forme d'entrées structure=chunks ; pour strongholds, c'est l'étalement des anneaux. Les temples, mineshafts et netherbridges gardent leur propre séparation, que ce réglage n'atteint pas. Pour les monuments, une séparation aussi grande que l'espacement est ramenée à un de moins que l'espacement, et le journal le signale                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `structureMost`                 | liste                                          | vide                                                                       | Le nombre maximal de villages qu'une dimension peut contenir, sous forme villages=nombre (par exemple villages=100) ; les autres structures ne sont pas plafonnées : une fois ce nombre de villages fondés, plus aucun chunk n'en fonde d'autre, hors chunks imposés par structureAt. 0 ou une entrée absente ne fixe aucun plafond                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `structureSpawners`             | liste de `structure=entity`                    | vide                                                                       | Ce que fait apparaître le générateur de monstres d'une structure vanilla, séparé par des virgules pour un tirage aléatoire par générateur. Les quatre structures qui en placent un sont dungeons, mineshafts, les forteresses du Nether et strongholds                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `structureMinDistanceFromSpawn` | liste                                          | vide                                                                       | La distance au point d'apparition du monde à partir de laquelle une structure commence, en blocs, sous forme d'entrées structure=blocs. Mesurée depuis le point d'apparition du monde ; tant qu'un nouveau monde en choisit encore un, depuis le worldSpawn du pack s'il y en a un, sinon depuis l'origine du monde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `structureBiomes`               | liste                                          | vide                                                                       | Où une structure peut se générer, sous forme d'entrées structure=biome,biome nommant des identifiants de biome, les noms affichés par le jeu comme Birch Forest, des noms vanilla nus comme desert, ou des types de biome comme SANDY                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `structureBiomesAreBlacklist`   | liste de `structure=true` ou `structure=false` | vide                                                                       | Le sens de la liste de biomes de chaque structure                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `structureSpawns`               | liste                                          | vide                                                                       | Les créatures qu'une structure fait apparaître quel que soit le biome, sous forme d'entrées structure=namespace:entity:poids:min:max, séparées par des virgules. La liste remplace entièrement la liste de créatures propre à la structure, quel que soit le type de chaque créature ; une liste vide après le = ne fait rien apparaître                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `structureAt`                   | liste de `structure=x,z`                       | vide                                                                       | Fixe une structure à un endroit exact. Voir [Structures à des endroits précis](07-generating-the-world.md#structures-à-des-endroits-précis)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `structureAdaptation`           | liste                                          | mansions `beard_thin` ; toute autre structure garde son adaptation vanilla | La manière dont le terrain s'adapte à une structure, sous forme d'entrées structure=mode avec les modes none, bury, beard_thin, beard_box et encapsulate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `terrainAdaptation`             | booléen                                        | `false`                                                                    | `true` : pose les rues de ville propres à RDPL, ancrées dans le terrain au lieu de reposer sur des pilotis au-dessus de chaque creux, et lit avec elles les options villagePath et villageRail. Modifie le terrain : un monde créé avec cette option activée diffère d'un monde créé sans. Les villes sont semées comme l'indique villageCitySpacing, et à 0 il n'y en a aucune. `false` : RDPL ne pose pas ses propres rues de ville                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePieces`                 | liste                                          | vide                                                                       | Parcelles de village nommées ici, une par ligne, par l'identifiant complet d'un fichier villages comme mypack:smithy, par son nom nu, ou par le nom de la structure que construit une parcelle de modèle. Tant que villagePiecesAreBlacklist est `true`, une structure nommée ici est aussi laissée vide partout où le jeu la charge, y compris les maisons de village du jeu, comme minecraft:village/plains/houses/plains_small_house_1                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePiecesAreBlacklist`     | booléen                                        | `true`                                                                     | `true` : les parcelles de villagePieces sont bloquées. `false` : seules ces parcelles sont construites                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villageBlocks`                 | liste                                          | vide                                                                       | Les blocs avec lesquels les parcelles de village sont construites, sous forme de paires original=remplacement, minecraft:cobblestone=mypack:ruby_brick. Chaque côté peut porter un état entre crochets, que l'original doit alors respecter exactement. Une paire peut ajouter une chance sur 100, minecraft:cobblestone=minecraft:mossy_cobblestone,20, pesée à partir de la graine du monde à l'endroit où le bloc est posé, at=bloc pour ne s'appliquer que là où se trouve ce bloc, et under=bloc seulement au-dessus de lui. Les paires sans chance ni condition s'appliquent en premier, si bien qu'une paire conditionnelle peut altérer leur résultat. Elle régit les fermes et les maisons de village du jeu qu'une ville construit ; les rues, puits, lampadaires et les structures de vos parcelles de modèle ne sont jamais régis. Vide, chaque bloc reste tel qu'il est posé |

### Apparition

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "surfaceDayMonsterRate": 0.0,
    "surfaceNightMonsterRate": 1.0,
    "undergroundDayMonsterRate": 1.0,
    "undergroundNightMonsterRate": 1.0,
    "monsterCap": 40,
    "creatureCap": 10,
    "ambientCap": 15,
    "waterCreatureCap": 5,
    "monsterSpawnLight": 0,
    "skyAnimals": true,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

`control.spawning` décide de ce groupe : plafonds d'apparition des créatures, taux d'apparition des monstres et plafond de luminosité.

| Réglage                       | Type                    | Défaut | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------------------- | ----------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | nombre, 0.0 à 4.0       | `1.0`  | Multiplicateur de l'apparition des monstres en surface de jour, `1.0` correspondant au vanilla : on peut ainsi désactiver l'apparition en surface en plein jour sans toucher aux grottes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `surfaceNightMonsterRate`     | nombre, 0.0 à 4.0       | `1.0`  | Idem pour la surface de nuit                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `undergroundDayMonsterRate`   | nombre, 0.0 à 4.0       | `1.0`  | Idem pour le sous-sol de jour                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `undergroundNightMonsterRate` | nombre, 0.0 à 4.0       | `1.0`  | Idem pour le sous-sol de nuit                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `monsterCap`                  | entier, -1 à 1000       | `-1`   | Combien de monstres peuvent être chargés en même temps. Le vanilla est à 70, et `-1` n'y touche pas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `creatureCap`                 | entier, -1 à 1000       | `-1`   | Idem pour les animaux passifs. Le vanilla est à 10                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `ambientCap`                  | entier, -1 à 1000       | `-1`   | Idem pour les chauves-souris et consorts. Le vanilla est à 15                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `waterCreatureCap`            | entier, -1 à 1000       | `-1`   | Idem pour les calmars. Le vanilla est à 5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `monsterSpawnLight`           | entier, -1 à 15         | `-1`   | La lumière de bloc la plus forte dans laquelle un monstre peut encore apparaître, en plus des vérifications vanilla. -1 ne garde que la règle vanilla. Les générateurs de monstres ne sont pas concernés                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `skyAnimals`                  | booléen                 | `true` | `true` : les mobs autres que les monstres apparaissent naturellement sur la terre du ciel au-dessus du terrain vanilla, les îles du ciel avant tout. `false` : animaux, chauves-souris et tout autre mob qui n'est pas un monstre restent sur le sol en dessous. Les générateurs de monstres ne sont pas concernés                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `threatItems`                 | liste                   | vide   | Objets qui augmentent le niveau de menace d'un joueur, sous forme d'entrées objet=niveau,nombre avec un ,each ou ,batch facultatif à la fin, p. ex. minecraft:diamond_sword=5,1 ou minecraft:diamond=1,16,batch. Each, le mode par défaut, ajoute le niveau pour chaque exemplaire porté, sans en compter plus que nombre ; batch ajoute le niveau une fois pour chaque nombre d'exemplaires portés. Un nombre supérieur à la taille de pile de l'objet est ramené à cette taille. Toute entité chargée qui détient des objets est un porteur : l'inventaire principal, l'armure et la main secondaire d'un joueur, une pile jetée au sol, tout ce qui possède un inventaire d'objets comme une mule avec coffre ou un wagonnet avec coffre, et les objets tenus et l'armure des autres créatures. Vide, le niveau de menace est désactivé. |
| `threatLevels`                | liste                   | vide   | Les scores qui font entrer dans chaque palier, par ordre croissant : `10, 25, 50` donne donc trois paliers. Vide, le niveau de menace est désactivé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `threatMost`                  | entier, -1 à 100000     | `-1`   | Plafonne le score. `-1` ne le plafonne pas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `threatSpawnRate`             | nombre, 0.0 à 8.0       | `1.0`  | Multiplie l'apparition des monstres à moins de 128 blocs d'un porteur du palier supérieur, en plus des autres taux, les paliers inférieurs en recevant une part proportionnelle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `threatNotice`                | nombre, 0.0 à 64.0      | `0.0`  | De combien de blocs de plus les monstres, vanilla compris, repèrent un porteur du palier supérieur, là encore réparti sur les paliers inférieurs                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `threatSays`                  | liste de `band=message` | vide   | Les lignes affichées en jaune quand le palier d'un joueur change, le palier `0` étant la ligne pour le retour sous le premier palier                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

### Bedrock

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "flatBedrockDimensionsAreBlacklist": false,
    "bedrockLayers": 1,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomesAreBlacklist": true,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:cobblestone",
    "flatBedrockFillers": ["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"],
    "flatBedrockBiomeTypes": ["minecraft:is_ocean"],
    "flatBedrockRetrogen": true,
    "flatBedrockRetrogenKey": "0001"
  }
}
```

`control.bedrock` décide de ce groupe : bedrock plat et ses listes de dimensions et de biomes.

| Réglage                             | Type                       | Défaut                                                                                   | Rôle                                                                                                                                                                                                                                                                       |
| ----------------------------------- | -------------------------- | ---------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | booléen                    | `false`                                                                                  | `true` : remplace le bedrock irrégulier au fond du monde par des couches plates. Nouveaux chunks seulement, sauf si `flatBedrockRetrogen` vaut `true`. `false` : le bedrock reste irrégulier                                                                               |
| `flatBedrockDimensions`             | liste                      | `["minecraft:overworld"]`                                                                | Les dimensions où aplanir, par identifiant. Vide signifie toutes. Une dimension qu'un autre mod définit dans un fichier de dimension marche aussi par identifiant ; une dimension créée en code journalise un avertissement et reste telle quelle                          |
| `flatBedrockDimensionsAreBlacklist` | booléen                    | `false`                                                                                  | `true` : l'aplanissement ignore les dimensions listées. `false` : il ne s'applique qu'à elles                                                                                                                                                                              |
| `bedrockLayers`                     | entier, 1 à 5              | `1`                                                                                      | Combien de couches de bedrock restent                                                                                                                                                                                                                                      |
| `flatBedrockBiomes`                 | liste de noms de biomes    | vide                                                                                     | Les biomes où aplanir, par nom d'affichage ou nom du registre. Vide signifie tous les biomes                                                                                                                                                                               |
| `flatBedrockBiomesAreBlacklist`     | booléen                    | `false`                                                                                  | `true` : l'aplanissement ignore les biomes listés. `false` : il ne s'applique qu'à eux                                                                                                                                                                                     |
| `flatBedrockRoof`                   | booléen                    | `false`                                                                                  | `true` : aplanit aussi le plafond de bedrock, là où une dimension en a un, comme le toit du Nether. `false` : le plafond reste tel quel                                                                                                                                    |
| `flatBedrockFiller`                 | bloc                       | vide                                                                                     | Ce qui remplace le bedrock retiré. Vide, le choix dépend de la dimension : pierre, netherrack, pierre de l'End                                                                                                                                                             |
| `flatBedrockFillers`                | liste de `dimension=block` | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | Un remplissage par dimension, qui prend le pas sur `flatBedrockFiller` pour les dimensions nommées                                                                                                                                                                         |
| `flatBedrockBiomeTypes`             | liste                      | vide                                                                                     | Types de biome où aplanir le bedrock, en plus de flatBedrockBiomes, par étiquette de biome comme minecraft:is_ocean ou par nom de type 1.12.2 comme OCEAN. flatBedrockBiomesAreBlacklist s'applique aussi à eux                                                            |
| `flatBedrockRetrogen`               | booléen                    | `false`                                                                                  | `true` : aplanit aussi le bedrock des chunks qui existent déjà. Chaque chunk n'est traité qu'une fois et s'en souvient, et on ne peut pas revenir en arrière : le motif d'origine n'est enregistré nulle part. `false` : les chunks qui existent déjà gardent leur bedrock |
| `flatBedrockRetrogenKey`            | texte                      | `0000`                                                                                   | Modifiez-la pour rendre de nouveau chaque chunk éligible à l'aplanissement du bedrock                                                                                                                                                                                      |

### Ticks ralentis au loin

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "slowDistantEntities": true,
    "slowedKinds": ["items", "experience", "projectiles"],
    "slowDistance": 192,
    "slowRate": 4,
    "neverSlowed": ["minecraft:armor_stand"],
    "slowRecheck": 20
  }
}
```

`control.entities` décide de ce groupe : le rythme ralenti des entités éloignées de tous les joueurs.

| Réglage               | Type              | Défaut                    | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------------------- | ----------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `slowDistantEntities` | booléen           | `true`                    | `true` : fait avancer moins souvent les entités éloignées de tous les joueurs. Rien n'est jamais laissé sans tick, seulement mis à jour à un rythme plus lent. `false` : chaque entité avance à plein rythme                                                                                                                                                                                                                                                 |
| `slowedKinds`         | liste             | `["items", "experience"]` | Les types qui reçoivent moins de ticks : items, experience, projectiles, ce dernier regroupant flèches, tridents, boules de neige, œufs, potions, fioles d'expérience et perles de l'Ender lancés, ainsi que les crachats de lama. Tout ce qui réfléchit par lui-même est toujours ralenti à la place, sans qu'il soit nommé ici : il choisit moins souvent ce qu'il fait ensuite, tout en se déplaçant à chaque tick. Les machines ne sont jamais ralenties |
| `slowDistance`        | entier, 64 à 4096 | `192`                     | À quelle distance du joueur le plus proche, en blocs, un chunk est ralenti. Le jeu cesse de signaler à un joueur la plupart des entités au-delà de 64, donc rien en dessous                                                                                                                                                                                                                                                                                  |
| `slowRate`            | entier, 1 à 20    | `4`                       | Un tick sur autant est accordé à un chunk ralenti. 1 n'est aucun ralentissement, 20 est une fois par seconde                                                                                                                                                                                                                                                                                                                                                 |
| `neverSlowed`         | liste             | vide                      | Entités laissées tranquilles quelle que soit leur distance, sous la forme namespace:name                                                                                                                                                                                                                                                                                                                                                                     |
| `slowRecheck`         | entier, 1 à 100   | `20`                      | À quelle fréquence, en ticks, la distance au joueur le plus proche est recalculée. Chaque joueur compte pour lui-même : quelqu'un d'isolé au loin garde donc son propre espace calme autour de lui                                                                                                                                                                                                                                                           |

### Terrain, retenues et ce que dit le mod

*ce que fait chaque groupe*

`control.chunks` décide de ce groupe : le rayon des chunks de spawn, la prégénération, la régénération rétroactive et la réinitialisation, les lignes de bienvenue, la carte de messages et les toasts du jeu.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": false,
    "adoptExistingChunks": false,
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": true,
    "hiddenToasts": ["periodic_notification"],
    "pregenOnNewWorld": 63,
    "pregenToBorder": false,
    "pregenAllDimensions": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenBackup": false,
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": false,
    "resetClearsExperience": false,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "rubyworld:rebuild_arena"
  }
}
```

`config/resourcedatapackloader-common.toml`

```toml
[worldgen]
retrogen = false
adoptExistingChunks = false

[chunks]
saysCard = true
saysIcon = "minecraft:compass"
saysColor = "1E2630"
saysImage = "rubyworld:textures/gui/card.png"
saysBackground = true
saysFont = "rubyworld:runes"
toasts = true
hiddenToasts = ["periodic_notification"]
pregenOnNewWorld = 63
pregenToBorder = false
pregenAllDimensions = false
pregenResume = true
pregenChunksInFlight = 32
pregenBackup = false
resetClearsEntities = true
resetClearsScores = true
resetClearsInventory = false
resetClearsExperience = false
spawnChunkRadius = 128
spawnChunkRadii = ["minecraft:overworld=64"]
welcomeSays = ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"]
pregenBorderLimit = 8192
pregenDimensions = ["minecraft:overworld", "minecraft:the_nether"]
pregenDimensionsWhenEntered = ["minecraft:the_end"]
pregenRunningSays = "Building your world, %d%% done"
pregenFinishedSays = "Your world is ready"
pregenStoppedSays = "World building stopped"
pregenSpectatingSays = "Spectating until the world is ready"
pregenLogo = "center"
pregenBackupSays = "Pack requested world backup"
resetSays = "Pack requested map reset"
resetSendsTo = "spawn"
resetRuns = "rubyworld:rebuild_arena"
```

| Réglage                       | Type                | Défaut                                   | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------------------------- | ------------------- | ---------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`                    | booléen             | `false`                                  | `true` : met à niveau les chunks existants avec les entrées de worldgen portant \"retrogen\": true. `false` : les chunks qui existent déjà sont laissés tels quels. Les chunks sont marqués à leur génération dans les deux cas : le mettre à `true` plus tard ne touche donc que les chunks plus anciens que le pack                                                                                                                                                                                                                                                                                                                                    |
| `adoptExistingChunks`         | booléen             | `false`                                  | `true` : traite les chunks qui existent déjà comme s'ils avaient été générés par ce pack, en les marquant au lieu de les laisser à la régénération rétroactive. Mettez-le à `true` quand vous remplacez un mod qui générait déjà le même minerai, afin que la régénération rétroactive ne le double jamais. Les entrées de worldgen ajoutées plus tard s'y régénèrent quand même. `false` : les chunks qui existent déjà sont laissés à la régénération rétroactive                                                                                                                                                                                      |
| `saysCard`                    | booléen             | `false`                                  | `true` : affiche les lignes que dit ce mod, l'accueil, la note de création du terrain que reçoit un joueur qui se connecte en cours de route et la fin de l'exécution (la progression en cours reste dans la barre d'action), ainsi que les lignes de menace, sous forme de carte dans le coin inférieur droit au lieu du chat. La carte glisse dans l'écran, reste huit secondes puis s'estompe, et s'affiche aussi par-dessus un écran ouvert. `false` : les lignes s'affichent dans le chat                                                                                                                                                           |
| `saysIcon`                    | texte               | vide                                     | Un objet dessiné sur la carte, p. ex. minecraft:compass. Vide, aucun n'est dessiné                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `saysColor`                   | texte               | vide                                     | La couleur de fond de la carte en hexadécimal, p. ex. 1E2630. Vide, un gris ardoise sombre est utilisé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `saysImage`                   | texte               | vide                                     | Un PNG des ressources client du pack étiré sur la carte comme arrière-plan, p. ex. rubyworld:textures/gui/card.png, dessiné par-dessus la couleur. Vide, aucun n'est dessiné                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `saysBackground`              | booléen             | `true`                                   | `true` : dessine le panneau, la bordure et la bande de couleur de la carte, ainsi que le fond sombre derrière l'accueil et les notes de retenue. `false` : il ne reste que le texte, qui garde son ombre, et saysImage s'il est défini                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `saysFont`                    | texte               | vide                                     | Une police pour le texte de la carte, nommée namespace:name, p. ex. rubyworld:runes pour le fichier assets/rubyworld/font/runes.json du pack. Vide, la police de RDPL est utilisée                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `toasts`                      | booléen             | `false`                                  | `true` : affiche les toasts du jeu, les fenêtres contextuelles du coin supérieur droit pour les progrès, les recettes débloquées, les conseils du tutoriel et les avis système, y compris ceux des autres mods. `false` : aucun n'est affiché. Prend effet au prochain monde ou serveur rejoint. Un modèle de monde peut lister à la place les types à afficher                                                                                                                                                                                                                                                                                          |
| `hiddenToasts`                | liste               | `["unsecure_server_warning"]`            | Toasts qui ne s'affichent jamais, même quand `toasts` affiche leur sorte. Un toast système se nomme par son identifiant en minuscules et tout autre par son nom de classe complet, y compris ceux des mods. La liste du serveur parvient à chaque joueur à sa connexion, et `unsecure_server_warning` s'affiche avant qu'elle n'arrive, donc la liste de chaque joueur décide de celui-là. Prend effet au prochain monde ou serveur rejoint. Un modèle de monde définit la même liste comme `hiddenToasts`                                                                                                                                               |
| `pregenOnNewWorld`            | entier, 0 à 8192    | `0`                                      | Jusqu'où autour du point d'apparition, en chunks, un monde voit son terrain créé avant que quiconque y joue. Le jeu en crée 12 autour du point d'apparition de lui-même : 12 est donc le plancher et 0 désigne ce plancher plutôt que rien : le terrain que le jeu allait créer de toute façon est adopté et éclairé en une seule passe organisée au lieu d'arriver au compte-gouttes. Augmentez-le pour aller plus loin que le jeu                                                                                                                                                                                                                      |
| `pregenToBorder`              | booléen             | `false`                                  | `true` : un nouveau monde voit son terrain créé jusqu'à sa bordure de monde au lieu d'un nombre fixe de chunks, centré sur la bordure plutôt que sur le point d'apparition. Un monde dont la bordure n'a jamais été resserrée n'a pas de bordure à atteindre et est ignoré. `false` : le terrain est créé sur un nombre fixe de chunks autour du point d'apparition                                                                                                                                                                                                                                                                                      |
| `pregenAllDimensions`         | booléen             | `false`                                  | `true` : crée le terrain de chaque dimension que contient le serveur, y compris celles des mods, l'Overworld d'abord et les autres par ordre d'identifiant, au lieu des seules dimensions de pregenDimensions. Celles nommées dans pregenDimensionsWhenEntered restent réservées à leur premier visiteur. `false` : seules les dimensions de pregenDimensions sont créées                                                                                                                                                                                                                                                                                |
| `pregenResume`                | booléen             | `false`                                  | `true` : une exécution arrêtée ou interrompue reprend où elle s'était arrêtée au prochain chargement du monde, plutôt que de repartir de zéro. `false` : elle repart de zéro                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `pregenChunksInFlight`        | entier, 1 à 512     | `32`                                     | Combien de chunks une exécution de création de terrain demande au jeu à la fois. Plus, c'est garder les threads de génération plus occupés et le serveur moins réactif pour celui qui est retenu en attente                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `pregenBackup`                | booléen             | `false`                                  | `true` : copie le monde dans une sauvegarde intacte une fois la prégénération terminée, tant que les joueurs sont encore retenus. La copie est ce qu'une réinitialisation restaurerait, et une copie dont les packs ne correspondent plus est jetée et refaite. `false` : aucune sauvegarde n'est copiée                                                                                                                                                                                                                                                                                                                                                 |
| `resetClearsEntities`         | booléen             | `true`                                   | `true` : supprime toutes les entités qui ne sont pas des joueurs quand la carte est réinitialisée. `false` : les entités restent en place                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `resetClearsScores`           | booléen             | `true`                                   | `true` : remet à zéro chaque objectif que tient le pack quand la carte est réinitialisée, pour qu'une nouvelle partie reparte de zéro. Les équipes elles-mêmes sont conservées. `false` : les scores restent tels quels                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `resetClearsInventory`        | booléen             | `false`                                  | `true` : vide l'inventaire de chaque joueur, armure et main secondaire comprises, quand la carte est réinitialisée. `false` : les inventaires sont conservés                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `resetClearsExperience`       | booléen             | `false`                                  | `true` : remet l'expérience de chaque joueur au niveau zéro quand la carte est réinitialisée. `false` : l'expérience est conservée                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `spawnChunkRadius`            | entier, 0 à 1024    | `128`                                    | À quelle distance du point d'apparition, en blocs, les chunks sont maintenus chargés, qu'un joueur soit là ou non, arrondie en chunks entiers selon (blocs + 8) / 16 de chaque côté : 128 maintient donc 8 chunks de chaque côté. Au démarrage d'un monde, l'Overworld prépare un carré plus large de 4 chunks de chaque côté avant que le serveur soit prêt, soit 25 sur 25 chunks à 128. 0 n'en prépare ni n'en maintient aucun, et la zone d'apparition se décharge comme n'importe où ailleurs. RDPL maintient les chunks avec ses propres tickets : en 1.21.1, la règle de jeu spawnChunkRadius ne fait donc rien tant que cette clé est en vigueur |
| `spawnChunkRadii`             | liste               | vide                                     | Un rayon pour l'Overworld écrit sous la forme dimension=blocs, comme dans minecraft:overworld=64, qui prend le pas sur spawnChunkRadius. Seul l'Overworld a des chunks de spawn : une entrée pour toute autre dimension ne change rien                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `welcomeSays`                 | liste               | `[WELCOME]`                              | Lignes de bienvenue, affichées en vert à chaque connexion et après la prégénération. Une entrée nue est la ligne valable partout ; une entrée dimension=message la remplace pour cette dimension et accueille aussi chaque arrivée dans celle-ci, p. ex. minecraft:the_nether=Welcome to the Nether!. Un message vide après le = rend cette dimension muette ; une liste vide n'affiche rien. Laissée à cette valeur par défaut, elle parle la langue de chaque joueur                                                                                                                                                                                   |
| `pregenBorderLimit`           | entier, 1 à 1875000 | `8192`                                   | La limite la plus lointaine qu'une bordure peut atteindre, en chunks de chaque côté, avant que la création du terrain jusqu'à elle soit refusée. Elle sert à empêcher une erreur de tourner pendant des semaines, pas à être relevée, et un pack ne peut pas la définir. Un carré de 8192 contient 268 millions de chunks **Configuration uniquement.**                                                                                                                                                                                                                                                                                                  |
| `pregenDimensions`            | liste               | `["minecraft:overworld"]`                | Les dimensions dans lesquelles un nouveau monde voit son terrain créé, par identifiant, dans l'ordre indiqué, l'une après l'autre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `pregenDimensionsWhenEntered` | liste               | vide                                     | Les dimensions dont le terrain est créé non pas d'avance mais la première fois que quelqu'un y met le pied, avec la même portée, en retenant tout le monde de la même façon jusqu'à la fin. Une dimension nommée ici et dans pregenDimensions est simplement créée d'avance                                                                                                                                                                                                                                                                                                                                                                              |
| `pregenRunningSays`           | texte               | `World pregeneration running, %d%% done` | Le message de progression que voient les joueurs pendant la génération du monde, où %d est le pourcentage et un second %s la dimension. Vide, ils ne reçoivent aucun message. Laissé à cette valeur par défaut, il parle la langue de chaque joueur                                                                                                                                                                                                                                                                                                                                                                                                      |
| `pregenFinishedSays`          | texte               | `World pregeneration finished`           | Le message que voient les joueurs quand la génération se termine. Vide, ils ne reçoivent aucun message. Laissé à cette valeur par défaut, il parle la langue de chaque joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `pregenStoppedSays`           | texte               | `World pregeneration stopped`            | Le message que voient les joueurs quand la génération est arrêtée avant la fin. Vide, ils ne reçoivent aucun message. Laissé à cette valeur par défaut, il parle la langue de chaque joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `pregenSpectatingSays`        | texte               | `Spectating until the world is ready`    | Le message au milieu de l'écran que voient les joueurs tant qu'ils sont retenus en spectateur pendant la génération du monde. Vide, rien n'est affiché. Laissé à cette valeur par défaut, il parle la langue de chaque joueur                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `pregenLogo`                  | texte               | `center`                                 | L'emplacement du logo à la fin de la prégénération : left, center ou right, au-dessus du texte du milieu de l'écran. Il est toujours affiché ; un mot inconnu est lu comme center                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `pregenBackupSays`            | texte               | `Pack requested world backup`            | Le message au milieu de l'écran que voient les joueurs pendant la copie de cette sauvegarde. Vide, rien n'est affiché                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `resetSays`                   | texte               | `Pack requested map reset`               | La ligne au milieu de l'écran montrée aux joueurs pendant que /rdpl reset remet la carte en place. Vide, la réinitialisation se fait en silence                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `resetSendsTo`                | texte               | `spawn`                                  | L'endroit où les joueurs sont placés par une réinitialisation : spawn, une position sous la forme x,y,z, ou dimension:x,y,z pour les envoyer dans un autre monde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `resetRuns`                   | texte               | vide                                     | Une fonction exécutée une fois que la réinitialisation a vidé la carte, nommée namespace:path. Vide, rien n'est exécuté                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

### Monde du vide

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidWorldDimensions": ["minecraft:overworld"],
    "voidWorldDimensionsAreBlacklist": false,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformHeight": 64,
    "voidPlatformSize": 5
  }
}
```

`control.voidWorld` décide de ce groupe : la génération d'un monde du vide et sa plateforme.

| Réglage                           | Type                 | Défaut                    | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| --------------------------------- | -------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | booléen              | `false`                   | `true` : génère les dimensions listées comme un espace vide avec une plateforme au point d'apparition et rien de vivant, via le préréglage généré pour les trois dimensions vanilla et via les fichiers de dimension propres à un pack ; toute autre dimension listée est vidée au fur et à mesure que son terrain est créé. Le choix est conservé avec le monde à sa création : le mettre à `true` ou à `false` plus tard laisse un monde existant tel qu'il était. `false` : les dimensions listées sont générées normalement |
| `voidWorldDimensions`             | liste                | `["minecraft:overworld"]` | Les dimensions rendues vides, par identifiant. Vide, cela signifie aucune, ou toutes les dimensions quand `voidWorldDimensionsAreBlacklist` vaut `true`. Une dimension qu'un autre mod définit dans un fichier de dimension marche aussi par identifiant, par un remplacement généré de ce fichier ; une dimension créée en code journalise un avertissement et reste telle quelle                                                                                                                                              |
| `voidWorldDimensionsAreBlacklist` | booléen              | `false`                   | `true` : les dimensions listées sont celles qu'on laisse intactes. `false` : seules les dimensions listées sont touchées                                                                                                                                                                                                                                                                                                                                                                                                        |
| `voidPlatformBlock`               | bloc                 | `minecraft:stone`         | De quoi la plateforme est faite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `voidPlatformHeight`              | entier, -2032 à 2031 | `64`                      | Le y auquel se trouve la plateforme du monde du vide                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `voidPlatformSize`                | entier, 1 ou plus    | `9`                       | La largeur de la plateforme, arrondie à l'impair inférieur pour qu'elle soit centrée sur le point d'apparition                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `voidWorld`                       | texte                | `default`                 | Génération d'un monde du vide et sa plateforme [default\|global\|off]                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

### Le dragon

*ce que fait chaque groupe*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Réglage       | Type    | Défaut | Rôle                                                                                                                                                                                                                                                |
| ------------- | ------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | booléen | `true` | `true` : l'ensemble a lieu : le dragon, sa barre, les cristaux, la fontaine sur laquelle il se tient, et la réapparition qu'un joueur déclenche avec des cristaux de l'End. `false` : rien de tout cela n'a lieu. Appartient au groupe `structures` |

`dragonFight` appartient au groupe `structures` et détermine si l'ensemble a lieu : le dragon, sa barre, les cristaux, la fontaine sur laquelle il se tient, et la réapparition qu'un joueur déclenche avec des cristaux de l'End. Un End vidé ne l'a pas sauf demande d'un pack, et un End ordinaire l'a sauf avis contraire d'un pack : il vaut donc la peine de définir `dragonFight` dans un sens comme dans l'autre.

[Sommaire](../../HOWTO.md#français) · [← Précédent](08-game-modes.md) · [Suivant →](09-control-2.md)
