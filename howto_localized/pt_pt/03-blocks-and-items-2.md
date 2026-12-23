[Índice](../../HOWTO.md#português-portugal) · [← Anterior](03-blocks-and-items-1.md) · [Seguinte →](04-crafting-loot-and-trade.md)

## Itens

*blocos e itens*

`<namespace>/items/*.json`

O caminho do ficheiro é o nome de registo do item, por isso `mypack/items/ruby.json` regista `mypack:ruby`. As chaves dentro de `variants` nomeiam os valores de metadados desse item, e o modelo de cada uma fica em `models/item/ruby/<key>.json`.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa. Uma chave marcada para um tipo é lida apenas por esse tipo.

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
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "rocket": "mypack:supply_rocket",
  "attackReach": 5.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": { "window": 40, "steps": [{ "damage": 1.0 }, { "damage": 1.5 }] },
  "fireSeconds": 10,
  "finisher": { "targets": ["minecraft:skeleton"], "health": 1.0, "damage": 150.0, "damageType": "fireworks", "push": { "horizontal": 2.0, "vertical": 4.0 } },
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" },
  "fallImmune": true,
  "explosionResistance": 0.1,
  "knockbackResistance": 0.6,
  "attractItems": { "radius": 6.0, "strength": 0.004 },
  "heldSound": "mypack:beam_hum",
  "onHit": [{ "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }],
  "unbreakable": false,
  "noBlockBreak": false,
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "bauble": "ring",
  "wornEffects": [{ "potion": "minecraft:night_vision", "amplifier": 0, "ambient": false, "showParticles": false }],
  "wornAttributes": [{ "attribute": "generic.maxHealth", "amount": 2.0, "operation": 0 }],
  "needs": { "advancement": "mypack:story/ruby", "team": "miners" },
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "meta": 0,
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "oreDict": ["foodRuby"],
      "potion": "minecraft:speed,600,1",
      "potions": [{ "potion": "minecraft:regeneration", "duration": 100, "amplifier": 0, "chance": 50 }]
    },
    "dried_ruby_apple": { "meta": 1, "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Tipos de itens

*itens*

| Tipo                | O que obténs                                                                                                                                                  |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`             | Um item simples. Usado quando `type` está em falta                                                                                                            |
| `food`              | Comido, com fome e saturação                                                                                                                                  |
| `drink`             | Bebido em vez de comido, devolvendo um recipiente vazio                                                                                                       |
| `tool`              | Picareta, machado, pá ou espada a partir de um material                                                                                                       |
| `armor`             | Capacete, peitoral, calças ou botas a partir de um material                                                                                                   |
| `seed`              | Planta uma das tuas plantações                                                                                                                                |
| `potion`            | Aplica os teus efeitos de poção quando usada                                                                                                                  |
| `portway`           | Viaja até uma rota: abre o menu de todas as paragens ou vai até àquela a que está ligado. Ver [Rotas](03-blocks-and-items-1.md#rotas)                         |
| `potion_bottle`     | Guarda os teus tipos de poção e mostra-os num separador criativo                                                                                              |
| `container_upgrade` | Transforma um contentor colocado num maior, mantendo o que tem dentro. Ver [Melhorar um contentor](03-blocks-and-items-1.md#melhorar-um-contentor)            |
| `rocket`            | Coloca uma das tuas variantes de foguetão do Galacticraft numa plataforma de lançamento                                                                       |
| `record`            | Um disco de música que toca numa jukebox. As suas chaves `jukebox` estão escritas abaixo                                                                      |
| `bow`               | Um arco com durabilidade, item de reparação, dano de flecha, velocidade de flecha, tempo de tensão e dispersão próprios. As suas chaves estão escritas abaixo |

Um `potion_bottle` lista o que pode guardar com `potionTypes`, uma lista de nomes de tipos de poção como `["mypack:ruby_tonic"]`. Um com a lista vazia não regista nada, e o registo avisa.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Chave       | Significado                                                                                                                                              |
| ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | Um nome de item, como outro `potion_bottle` ou `minecraft:splash_potion`. Pólvora no suporte de poções transforma este frasco nele. Predefinição: nenhum |
| `lingering` | Um nome de item em que o sopro de dragão transforma a forma `splash`, por isso precisa de `splash`. Predefinição: nenhum                                 |

Um `rocket` indica a variante de entidade que coloca com `rocket`. Precisa do Galacticraft e, sem ele ou sem `rocket`, não regista nada, e o registo avisa. Ver os foguetões do Galacticraft em Variantes de entidades.

Um `record` é um disco de música. O seu objeto `jukebox` dá o nome da música e como se comporta numa jukebox.

```json
{
  "type": "record",
  "jukebox": {
    "sound": "mypack:song_one",
    "ticks": 2400,
    "comparator": 7
  }
}
```

| Chave                | Obrigatório | Valor              | Predefinição                 | O que faz                                                                                                                                                                                              |
| -------------------- | ----------- | ------------------ | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `jukebox.sound`      | sim         | id de som          | nenhum                       | A música que a jukebox toca. Sem ela, é registado um erro no log e o item não é registado                                                                                                              |
| `jukebox.ticks`      | não         | inteiro, 1 ou mais | a música nunca acaba sozinha | A duração da música em ticks. O 1.12.2 ignora-a, já que uma jukebox do 1.12.2 nunca acaba uma música                                                                                                   |
| `jukebox.comparator` | não         | 0 a 15             | ver abaixo                   | O nível que um comparador lê de uma jukebox com o disco. Omitido, o 1.12.2 mantém o nível do vanilla e o 1.20.1 e posteriores dão 1. Um valor fora de 0 a 15 é registado no log e tratado como omitido |

Um `bow` é um arco próprio. Cada chave é opcional, e um arco sem nenhuma delas é o arco do vanilla.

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

| Chave        | Obrigatório | Valor                                   | Predefinição  | O que faz                                                                                                                                                            |
| ------------ | ----------- | --------------------------------------- | ------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | não         | número inteiro, 0 ou mais               | `384`         | Disparos até partir. `0` nunca desgasta                                                                                                                              |
| `repair`     | não         | id de item, ou `#` e um nome de minério | nenhum        | O que o repara numa bigorna. Um nome de minério como `#gemRuby` aceita qualquer item com esse nome no dicionário de minérios                                         |
| `damage`     | não         | número decimal, 0 ou mais               | `1.0`         | Multiplica o dano base da seta. O poder soma-se por cima, como no vanilla                                                                                            |
| `velocity`   | não         | número decimal, 0 ou mais               | `1.0`         | Multiplica a velocidade da seta. Uma seta mais rápida também bate mais forte, como no vanilla                                                                        |
| `drawTime`   | não         | número decimal, 0.05 ou mais            | `1.0`         | Escala os 20 ticks que leva um puxão completo. `0.5` puxa em 10 ticks. A animação de puxar acompanha-o, por isso os valores `pull` do modelo continuam a ir de 0 a 1 |
| `inaccuracy` | não         | número decimal, 0 ou mais               | `1.0`         | Quanto as setas se desviam. `0` voa em linha reta                                                                                                                    |
| `ammo`       | não         | lista de ids de itens                   | qualquer seta | Só estes itens carregam o arco. Um que não seja um item de seta dispara uma seta simples, e é recolhido como uma seta simples                                        |

As chaves do arco num item de outro tipo ficam registadas no log e são ignoradas. O modelo fica por sua conta: usa as substituições habituais `pull` e `pulling`, como faz o modelo do arco vanilla.

Um item simples com `locates` é uma bússola localizadora. O clique direito procura o local mais próximo com esse nome e aponta o item para ele, e quem o segura fica a saber onde a agulha parou. O nome é uma estrutura vanilla como `Village`, o id de um bioma como `minecraft:river` ou um nome registado com `locateAs`. O item empilha só até 1, e `cooldown` define durante quanto tempo recusa outra pesquisa.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "cooldown": 100,
  "variants": {
    "seeker": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

O destino fica guardado na pilha, por isso o item continua a apontar para ele até ao próximo clique direito e gira em qualquer outra dimensão. A agulha é desenhada pelo modelo do próprio item, que usa a mesma substituição `angle` da bússola vanilla, uma entrada por fotograma:

`assets/mypack/models/item/seeker/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:items/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

Um item simples com `sleepingBag` é um saco-cama. Com um clique direito na face de cima de um bloco sólido, à noite, quem o segura deita-se no bloco acima. Aplicam-se as mesmas condições de uma cama: noite, uma dimensão que permita dormir e nenhuma criatura hostil a menos de oito blocos. A noite é saltada quando todos os jogadores dormem, como com as camas. Acordar não altera o ponto de reaparecimento, e o saco fica no inventário. `cooldown` impede que seja usado outra vez de imediato.

### Chaves de ficheiro de itens

*itens*

`<namespace>/items/*.json`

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
  ]
}
```

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.endereye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

Um nome de `locates` que começa por `#` é uma etiqueta, e esta versão não tem etiquetas de estruturas para isso: o item é registado sem `locates` e o log diz isso.

| Chave                 | Obrigatório       | Valor                                                        | Predefinição                     | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| --------------------- | ----------------- | ------------------------------------------------------------ | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | sim               | objeto de nome de variante para variante                     |                                  | Uma entrada por valor de metadados. A chave dá nome a esse valor no blockstate, no caminho do modelo e na chave de idioma. O nome de registo vem do próprio caminho do ficheiro                                                                                                                                                                                                                                                                                                                                                                                                    |
| `type`                | não               | um dos tipos acima                                           | `basic`                          | Que tipo o item assume                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `creativeTab`         | não               | nome do separador                                            | nenhum                           | O separador em que aparece                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `material`            | tool, armor       | nome do material                                             | nenhum                           | De qual dos teus materiais é feito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `toolClass`           | tool              | `pickaxe`, `axe`, `shovel`, `sword`, `hoe`                   | nenhum                           | Qual ferramenta é. Uma `hoe` é uma enxada vanilla feita do material: amanha a terra como a enxada do jogo, e `attackSpeed` não se aplica a ela                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `durability`          | bow               | número inteiro, 0 ou mais                                    | `384`                            | Disparos até o arco partir. Ver [Tipos de itens](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `repair`              | bow               | id de item ou nome de minério com `#`                        | nenhum                           | O que repara um arco. Ver [Tipos de itens](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `damage`              | bow               | número decimal                                               | `1.0`                            | Multiplica o dano de uma seta. Ver [Tipos de itens](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `velocity`            | bow               | número decimal                                               | `1.0`                            | Multiplica a velocidade de uma seta. Ver [Tipos de itens](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `drawTime`            | bow               | número decimal                                               | `1.0`                            | Escala o tempo de puxão completo. Ver [Tipos de itens](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `inaccuracy`          | bow               | número decimal                                               | `1.0`                            | Quanto as setas se desviam. Ver [Tipos de itens](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `ammo`                | bow               | lista de ids de itens                                        | qualquer seta                    | O que carrega o arco. Ver [Tipos de itens](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `slot`                | armor             | `head`, `chest`, `legs`, `feet`                              | nenhum                           | Onde é vestida. `helmet`, `chestplate`, `leggings` e `boots` também funcionam                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `eat`                 | food              | booleano                                                     | `false`                          | `true`: usa a animação de comer. `false`: não usa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `alwaysEdible`        | food              | booleano                                                     | `false`                          | `true`: pode ser comido com a barra de fome cheia. `false`: só quando há fome, como no vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `useDuration`         | drink, potion     | número inteiro, ticks                                        | `32`                             | Para `drink` e `potion`: quanto tempo demora a beber, em ticks (20 ticks = 1 segundo). Os outros tipos ignoram-no                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `attackReach`         | não               | número decimal, blocos                                       | `3.0`                            | Até onde chega um golpe com o item na mão principal. Vale também para o clique direito em criaturas. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `sweep`               | não               | objeto                                                       | nenhum                           | Fere também outras criaturas à volta de um golpe com força total. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `combo`               | não               | objeto                                                       | nenhum                           | Golpes dados com no máximo `window` ticks entre si percorrem `steps`. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `fireSeconds`         | não               | int, 0 ou mais                                               | `0`                              | Um golpe que acerta põe o alvo em chamas durante este número de segundos. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `fireSkips`           | não               | lista de ids ou tipos de entidade                            | nenhum                           | Mobs que um golpe certeiro nunca incendeia, como os que `finisher` já trata. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `finisher`            | não               | objeto                                                       | nenhum                           | Um golpe de acabamento contra os mobs listados, dado depois do golpe no fim do tick. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `chargeLeap`          | não               | objeto                                                       | nenhum                           | Mantém o uso premido e solte para lançar o jogador. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `landingSlam`         | não               | objeto                                                       | nenhum                           | Cair depois de tempo suficiente no ar fere e afeta tudo à volta. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `fallImmune`          | não               | booleano                                                     | `false`                          | Só armadura. `true` numa peça `feet`: quem a veste não sofre dano de queda. Outra ranhura ou outro tipo regista um erro no log e a chave é ignorada                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `explosionResistance` | não               | número decimal, 0 a 1                                        | `0`                              | Só armadura. A fração do dano de explosão retirada; `0.1` são dez por cento. Somada entre as peças usadas e limitada a `1`. É retirada antes de os pontos de armadura contarem                                                                                                                                                                                                                                                                                                                                                                                                     |
| `knockbackResistance` | não               | número decimal, 0 a 1                                        | `0`                              | Só armadura. Resistência ao recuo que a peça acrescenta enquanto está na ranhura que lhe corresponde; `0.6` são sessenta por cento, e `1` anula o recuo por completo. Soma-se à resistência ao recuo base de quem a veste e deixa de contar quando a peça é tirada                                                                                                                                                                                                                                                                                                                 |
| `attractItems`        | não               | objeto                                                       | nenhum                           | Puxa os itens largados para quem os tem, a cada tick: na armadura enquanto é usada, em qualquer outro item enquanto está na mão principal. Ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `heldSound`           | não               | nome de som                                                  | nenhum                           | Um som em ciclo para o jogador que tem o item em qualquer das mãos, como o zumbido de um sabre de luz, e que para assim que o item é trocado ou guardado. Só quem o segura o ouve, no volume máximo e sem direção. O som não precisa de outra entrada em `sounds.json` além da que indica o ficheiro                                                                                                                                                                                                                                                                               |
| `onHit`               | não               | lista de objetos                                             | nenhum                           | Cada entrada aplica um efeito de poção e/ou dano de área quando um golpe acerta. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `unbreakable`         | não               | `true` ou `false`                                            | `false`                          | O item não sofre desgaste e não mostra barra de dano                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `noBlockBreak`        | não               | `true` ou `false`                                            | `false`                          | Um golpe com o item na mão principal não parte nenhum bloco, como uma espada criativa faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `attackSpeed`         | não               | número decimal                                               | consoante a classe da ferramenta | Para `tool`, o atributo de velocidade de ataque, tal como numa espada, que é `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `cooldown`            | não               | número inteiro, ticks                                        | `0`                              | Para `food`, `drink` e `potion`, quanto tempo o item recusa nova utilização depois de ser consumido, e `runs` e `script` correm assim que for consumido; para um item com `rolls`, o tempo entre lançamentos; para um item com `runs`, quanto tempo até ao próximo clique direito, mostrado como a animação de recarga vanilla do item                                                                                                                                                                                                                                             |
| `container`           | food, drink       | nome de item                                                 | nenhum                           | O que fica para trás, como uma garrafa ou uma tigela, devolvido quando é consumido o último item de uma pilha                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `crop`                | seed              | nome de bloco                                                | nenhum                           | A plantação que planta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `soil`                | seed              | nome de bloco                                                | `minecraft:farmland`             | Onde pode ser plantada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `portway`             | portway           | objeto                                                       | nenhum                           | As definições de um item de viagem: as [chaves de rota](03-blocks-and-items-1.md#rotas) que valem para uma viagem, mais `consume` e `bind`. Ver [Itens de viagem](03-blocks-and-items-1.md#itens-de-viagem)                                                                                                                                                                                                                                                                                                                                                                        |
| `upgrade`             | container_upgrade | objeto                                                       | nenhum                           | As definições de um item de melhoria de contentor: `paths`, `consume` e `unopenedLoot`. Ver [Melhorar um contentor](03-blocks-and-items-1.md#melhorar-um-contentor)                                                                                                                                                                                                                                                                                                                                                                                                                |
| `rocket`              | rocket            | `namespace:name`                                             | nenhum                           | A variante de entidade que coloca                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `rolls`               | não               | `coin`, `d6`, `2d6+1`, um dado ou um baralho                 | nenhum                           | Para um item simples, um clique direito lança-o como `/rdplserver game` faria e comunica ao público predefinido do pacote. Ver [Dados e baralhos](08-game-modes.md#dados-e-baralhos)                                                                                                                                                                                                                                                                                                                                                                                               |
| `rollStore`           | não               | nome de um objetivo                                          | nenhum                           | Para um item com `rolls`, o objetivo da tabela de pontuação que recebe o total do lançamento como pontuação de quem o segura a cada utilização. Um objetivo que não existe faz o lançamento ser recusado com uma linha no chat                                                                                                                                                                                                                                                                                                                                                     |
| `bauble`              | não               | `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` | nenhum                           | A ranhura do Baubles em que o item pode ser usado, para qualquer tipo de item. Ignorada se o Baubles não estiver instalado                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `wornEffects`         | não               | lista de efeitos                                             | nenhum                           | Efeitos de poção mantidos em quem usa o item enquanto ele estiver na sua ranhura do Baubles, como `potion`, `amplifier`, `ambient` e `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `locates`             | não               | `Village`, `minecraft:river`                                 | nenhum                           | Num item simples, o clique direito procura o local mais próximo com esse nome e aponta o item para ele, como uma bússola. O nome é uma estrutura ou um bioma vanilla, ou um nome registado com `locateAs`. O item empilha só até 1. Vê o parágrafo da bússola localizadora acima                                                                                                                                                                                                                                                                                                   |
| `locatesEye`          | não               | booleano                                                     | `false`                          | `true`: para um item que `locates`, um clique direito que encontra o sítio também lança um olho de Ender do portador na direção dele, voando como um olho de Ender normal                                                                                                                                                                                                                                                                                                                                                                                                          |
| `locatesSound`        | não               | ID de evento sonoro                                          | nenhum                           | Para um item que `locates`, um som tocado ao portador a cada clique direito, como `minecraft:entity.endereye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `locatesRange`        | não               | número inteiro, blocos                                       | `0`                              | Para um item que `locates`, a que distância pode estar o sítio, medida na horizontal a partir do portador. Um sítio mais longe conta como não encontrado. `0` não põe limite                                                                                                                                                                                                                                                                                                                                                                                                       |
| `passesTurn`          | não               | booleano                                                     | `false`                          | Com `true`, num item simples, um clique direito passa a vez de quem o segura, como faz `/rdplserver game pass`. Com `false`, não passa. Ver [Por turnos](08-game-modes.md#por-turnos)                                                                                                                                                                                                                                                                                                                                                                                              |
| `wornAttributes`      | não               | lista de alterações de atributos                             | nenhum                           | Alterações de atributos mantidas em quem o usa enquanto o item estiver na sua ranhura do Baubles ou, num item de armadura, vestido na sua ranhura de armadura, como `attribute`, `amount` e `operation`                                                                                                                                                                                                                                                                                                                                                                            |
| `sleepingBag`         | não               | booleano                                                     | `false`                          | `true`: para um item simples, um clique direito sobre o topo de um bloco deita o portador a dormir, saltando a noite como uma cama. Nunca define o ponto de reaparecimento e não se gasta. Só funciona onde dormir é permitido. Ignorado com `locates`, `rolls` ou `passesTurn`. `false`: um clique direito não deita o portador                                                                                                                                                                                                                                                   |
| `firework`            | não               | objeto                                                       | nenhum                           | Um clique direito lança ou rebenta um fogo de artifício, com qualquer tipo de item. Ver [Fogos de artifício](#fogos-de-artifício)                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `runs`                | não               | id de função                                                 | nenhum                           | Um clique direito, no ar ou sobre um bloco, executa a função como e no sítio do portador, no servidor. Funciona nos itens simples e executa-se depois do uso fixo de `rolls`, `locates`, `passesTurn` ou `sleepingBag`, quando o item o tem; itens de ferramenta, armadura e contentor mantêm o seu próprio clique direito. Um item de comida, bebida ou poção executa-a assim que for consumido, e um script que devolva `"cancel"` salta a recarga. Uma função que nenhum pacote fornece é registada no log e nada é executado. Sem ela, um clique direito faz o que fazia antes |
| `script`              | não               | texto                                                        | nenhum                           | Um script a executar com clique direito, ver [Scripts](09-control-1.md#scripts). Pode ser definido junto com `runs`. Um script cujo resultado seja `"cancel"` ignora o cooldown do item                                                                                                                                                                                                                                                                                                                                                                                            |
| `needs`               | não               | objeto                                                       | nenhum                           | O que um jogador tem de cumprir para usar o item. Quem não o cumpre não pode clicar com o botão direito nem golpear com o item, e é avisado de que ainda não o pode usar. As chaves são `advancement` e as chaves de estado do `unlock` de um portão: `team`, `notTeam`, `anyTeam`, `tag`, `objective` com `scoreAtLeast`, e `scoreOf`. Ver o exemplo acima                                                                                                                                                                                                                        |
| `scriptFile`          | não               | caminho                                                      | nenhum                           | O mesmo, como um caminho em `scripts/` que termina em `.js`, ver [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `requires`            | não               | lista de ids de mods ou namespaces de pacotes                | nenhum                           | O ficheiro é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `weight`              | não               | número a partir de 0                                         | nenhum                           | Peso transportado de um item (para um bloco, do seu item), na unidade dos ficheiros de pesos. Prevalece sobre cada entrada dos ficheiros de pesos. Ver [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                                                                                                                                                                                                                                                              |
| `fireResistant`       | não               | `true` ou `false`                                            | `false`                          | `true`: o item largado não arde no fogo nem na lava                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `rarity`              | não               | `common`, `uncommon`, `rare`, `epic` ou uma cor do chat      | `common`                         | Define a raridade do item, que colore o nome. Uma cor como `gold` ou `dark_purple` também funciona. Prevalece sobre a `rarity` de cada variante. Um nome desconhecido regista um erro no log e o item passa a `common`                                                                                                                                                                                                                                                                                                                                                             |
| `rarityWhen`          | não               | lista de objetos                                             | nenhum                           | Uma raridade que depende da pilha. Cada entrada tem uma `rarity`, escrita como acima, e `nbt` (SNBT que os dados da pilha têm de conter), `damage` (os metadados da pilha), ou ambos. Prevalece a primeira entrada que corresponda, sobre a `rarity`                                                                                                                                                                                                                                                                                                                               |
| `glint`               | não               | booleano                                                     | sem alteração                    | `true`: o item mostra sempre o brilho de encantamento. `false`: nunca o mostra, mesmo encantado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `enchantability`      | não               | int, 0 ou mais                                               | sem alteração                    | Qualidade dos encantamentos que uma mesa de encantamentos dá ao item, em qualquer tipo de item. O ouro é 22                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `full3d`              | não               | booleano                                                     | sem alteração                    | `true`: segurado como uma ferramenta ou espada. `false`: segurado como um item simples                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `attributes`          | não               | objeto                                                       | nenhum                           | Modificadores de atributos somados aos do próprio item, como `{"generic.attackDamage": 4}`. A forma longa, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, define também a `operation` (`0` a `2`) e o `slot`: `mainhand`, `offhand`, `feet`, `legs`, `chest` ou `head`. Sem `slot`, usa-se a ranhura natural do item: a da própria peça numa armadura, `offhand` num escudo e `mainhand` nos restantes. Os modificadores somam-se aos do item, por isso uma espada de ferro com `+4` de dano de ataque mostra `1 + 5 + 4 = 10`                             |
| `repair`              | não               | `false`, ou um id de item, `ns:id:meta`, `#ore` ou `*`       | nenhum                           | `false` recusa a reparação na bigorna, embora dois itens iguais continuem a juntar-se. Um texto indica o que repara o item, ao custo do vanilla. `true` ou um texto vazio regista um erro e a reparação fica como estava. O `repair` do próprio item prevalece sobre qualquer ficheiro de regras de bigorna e funciona com as bigornas desligadas. Num `bow`, o texto continua a ser o material de reparação próprio do arco, como antes                                                                                                                                           |

`attractItems` aceita `radius`, em blocos (`4.0`, de 0.5 a 32), e `strength`, a força com que cada tick empurra um item na sua direção, em blocos por tick ao quadrado (`0.004`, de 0.0001 a 0.2; a gravidade é 0.04). Os itens que ainda não podem ser apanhados ficam em paz. Duas peças com `attractItems` puxam cada uma, por isso somam-se. Uma chave com valor fora do intervalo regista um erro no log e usa o valor padrão.

### Fogos de artifício

*itens*

Um objeto `firework` em qualquer item, seja qual for o seu `type`, faz de um clique direito o lançamento de um foguete. O foguete é um do vanilla, por isso o seu voo, o seu rebentamento vanilla e o seu dano funcionam como de costume, e os rebentamentos de partículas do próprio item vêm por cima.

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
    "detonate": "mypack:popcorn_burst",
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework.blast" },
      { "texture": "mypack:particle/popcorn", "count": 20, "pattern": "sphere" },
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

| Chave        | Obrigatória | Valor                      | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | ----------- | -------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | não         | objeto                     | nenhum       | Um clique direito com o item lança ou rebenta um fogo de artifício                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `replaceUse` | não         | booleano                   | `false`      | `false`: um item com um clique direito próprio (comida, bebida, uma ferramenta, `rolls`, `locates` e assim por diante) conserva-o, e o fogo de artifício só dispara agachado. Um item sem uso próprio dispara com um clique simples. `true`: um clique simples dispara sempre e o uso próprio do item perde-se                                                                                                                                                                                                                    |
| `mode`       | não         | `launch` ou `burst`        | `launch`     | `launch`: um foguete sobe durante `flight` e rebenta. `burst`: o foguete rebenta logo no alvo                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `on`         | não         | `block`, `air` ou `both`   | `block`      | `block`: clique direito num bloco, e o foguete fica na face clicada como um do vanilla. `air`: clique direito no ar, e começa 2 blocos ao longo do olhar. `both`: qualquer um                                                                                                                                                                                                                                                                                                                                                     |
| `flight`     | não         | inteiro de `0` a `3`       | `1`          | Tempo de voo como no vanilla, onde `1` é cerca de um segundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `consume`    | não         | booleano                   | `true`       | `true`: gasta-se um item por lançamento. O criativo nunca gasta nenhum. `false`: nenhum item é gasto                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `dispense`   | não         | booleano                   | `true`       | `true`: um dispensador dispara o item como foguete: `launch` do lado para onde está virado, `burst` no bloco à frente. `false`: o dispensador larga o item como faz sem `firework`                                                                                                                                                                                                                                                                                                                                                |
| `explosions` | não         | lista                      | nenhuma      | Os rebentamentos vanilla, cada um com as chaves abaixo. Uma lista vazia significa nenhum rebentamento vanilla e nenhum dano vanilla                                                                                                                                                                                                                                                                                                                                                                                               |
| `detonate`   | não         | id de função ou objeto     | nenhum       | Uma função executada na posição do foguete cada vez que ele detona, no servidor. O evento de script `firework_burst` dispara no mesmo momento. Uma função que nenhum pacote fornece é registada no log e nada é executado. A forma de objeto aceita `runs`, `script` ou `scriptFile`, `args` e `include`, todos opcionais, como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). A função corre primeiro e depois o script, com `pos` ligado. Um script que falha é registado e não altera nada |
| `burst`      | não         | objeto ou lista de objetos | nenhum       | Os rebentamentos do próprio item: partículas do item lançadas da posição do foguete quando detona. Um único objeto conta como uma lista de um                                                                                                                                                                                                                                                                                                                                                                                     |

**Chaves de uma entrada de `explosions`**

| Chave              | Obrigatória | Valor                                                    | Predefinição                    | O que faz                                                                                     |
| ------------------ | ----------- | -------------------------------------------------------- | ------------------------------- | --------------------------------------------------------------------------------------------- |
| `shape`            | não         | `small_ball`, `large_ball`, `star`, `creeper` ou `burst` | `small_ball`                    | A forma vanilla desse rebentamento                                                            |
| `colors`, `fade`   | não         | lista de cores hexadecimais                              | `colors` branco, `fade` nenhuma | As cores e as cores para que se desvanece, como os corantes do vanilla                        |
| `trail`, `twinkle` | não         | booleano                                                 | `false`                         | `true`: acrescenta o rasto e a cintilação do vanilla. `false`: não acrescenta nenhum dos dois |

**Chaves de uma entrada de `burst`**

| Chave      | Obrigatória           | Valor                                    | Predefinição                                            | O que faz                                                                                                                                                                                                                                                                                          |
| ---------- | --------------------- | ---------------------------------------- | ------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | sem `texture`         | nome de item                             | nenhum                                                  | O item cujo ícone as partículas mostram. Obrigatório a não ser que `texture` esteja definido; senão a entrada fica de fora, com um erro no log                                                                                                                                                     |
| `texture`  | não                   | caminho da textura                       | nenhum                                                  | Uma partícula desenhada a partir de uma textura em vez de um item: `mypack:particle/popcorn` é `assets/mypack/textures/particle/popcorn.png`. Precisa do RDPL no cliente; um cliente sem ele não vê nenhuma partícula desta entrada. Com `particle` e `texture` ambos definidos, é usado `texture` |
| `count`    | não                   | inteiro de `1` a `200`                   | `40`                                                    | Quantas partículas                                                                                                                                                                                                                                                                                 |
| `speed`    | não                   | decimal                                  | `0.3`                                                   | Velocidade das partículas, em blocos por tick                                                                                                                                                                                                                                                      |
| `pattern`  | não                   | `sphere`, `ring`, `fountain` ou `points` | `sphere`                                                | `sphere`: todas as direções. `ring`: um círculo horizontal plano. `fountain`: um cone para cima. `points`: a lista `points`                                                                                                                                                                        |
| `points`   | com `pattern: points` | lista de `[x, y, z]`                     | nenhum                                                  | Uma partícula por ponto, lançada nessa direção escalada para `speed`. `count` é ignorado. Sem um ponto utilizável a entrada é omitida                                                                                                                                                              |
| `spread`   | não                   | decimal de `0` a `1`                     | `0`                                                     | Variação aleatória somada a cada direção                                                                                                                                                                                                                                                           |
| `delay`    | não                   | inteiro de `0` a `40`                    | `0`                                                     | Ticks depois da detonação em que esta entrada dispara, a partir de onde o foguete rebentou                                                                                                                                                                                                         |
| `sound`    | não                   | nome de som                              | o estrondo quando `explosions` está vazio, senão nenhum | Um som que o servidor toca na detonação. O rebentamento vanilla toca o seu                                                                                                                                                                                                                         |

**Qualquer forma são dados.** Um padrão `points` aceita as direções que escreveres, por isso um coração, uma letra ou um anel de grãos não precisa de código. Dá-lhe as entradas que a forma pedir, e usa `delay` para desenhar uma depois da outra.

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

**Fabrico de um fogo de artifício**

Um pacote pode fabricar um foguete e uma estrela como receitas próprias. As receitas são dinâmicas, por isso nenhuma aparece no livro de receitas nem no JEI. Um foguete fabricado é lançado com o voo e as explosões vanilla da sua grelha, e não com o `flight` e os `explosions` do objeto `firework` do item; as suas entradas `burst` continuam a vir desse objeto. Um foguete fabricado sem estrela não tem explosões vanilla, e os `explosions` não são acrescentados, como no vanilla.

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "item": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "item": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**Chaves de uma receita de foguete**

| Chave       | Obrigatório | Valor                                    | Predefinição                        | O que faz                                                                                                                                                       |
| ----------- | ----------- | ---------------------------------------- | ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | sim         | `resourcedatapackloader:firework_rocket` | nenhum                              | O tipo de receita                                                                                                                                               |
| `result`    | não         | objeto de item com `item` e `count`      | `minecraft:fireworks`, contagem `3` | O foguete fabricado                                                                                                                                             |
| `paper`     | não         | objeto de item                           | `minecraft:paper`                   | O único papel que a grelha aceita                                                                                                                               |
| `powder`    | não         | objeto de item                           | `minecraft:gunpowder`               | O voo: o número de pólvora na grelha, de `1` até `maxPowder`                                                                                                    |
| `star`      | não         | objeto de item                           | `minecraft:firework_charge`         | Cada estrela na grelha acrescenta a sua explosão vanilla, a partir do seu `Explosion`. Uma estrela sem nenhuma não acrescenta nada. Qualquer número de estrelas |
| `maxPowder` | não         | número inteiro `1` a `3`                 | `3`                                 | A pólvora máxima que a grelha aceita                                                                                                                            |

**Chaves de uma receita de estrela**

| Chave                 | Obrigatório | Valor                                                    | Predefinição                                                                      | O que faz                                                                                                                                                             |
| --------------------- | ----------- | -------------------------------------------------------- | --------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | sim         | `resourcedatapackloader:firework_star`                   | nenhum                                                                            | O tipo de receita                                                                                                                                                     |
| `result`              | não         | objeto de item com `item` e `count`                      | `minecraft:firework_charge`, contagem `1`                                         | A estrela fabricada                                                                                                                                                   |
| `powder`              | não         | objeto de item                                           | `minecraft:gunpowder`                                                             | Exatamente um na grelha cria uma estrela nova. Sem nenhum, a grelha desvanece uma estrela do item resultado: os seus corantes passam a ser as cores de desvanecimento |
| `shapes`              | não         | lista de objetos com `ingredient` e `shape`              | carga de fogo `large_ball`, pepita de ouro `star`, cabeça `creeper`, pena `burst` | As formas. Uma lista `shapes` definida substitui a lista vanilla. No máximo um item de forma na grelha                                                                |
| `shapes[].ingredient` | sim         | objeto de item                                           | nenhum                                                                            | O item que dá a forma                                                                                                                                                 |
| `shapes[].shape`      | sim         | `small_ball`, `large_ball`, `star`, `creeper` ou `burst` | nenhum                                                                            | A forma vanilla que dá                                                                                                                                                |
| `flicker`             | não         | objeto de item                                           | `minecraft:glowstone_dust`                                                        | Acrescenta a cintilação vanilla. No máximo uma na grelha                                                                                                              |
| `trail`               | não         | objeto de item                                           | `minecraft:diamond`                                                               | Acrescenta o rasto vanilla. No máximo um na grelha                                                                                                                    |

Os corantes na grelha dão as cores, como no vanilla. Um item de estrela do pacote mostra as mesmas cores e a mesma descrição da forma que uma estrela vanilla. Um ingrediente que corresponda a duas chaves, como uma pólvora que também é uma estrela, corresponde à primeira chave verificada, por isso ingredientes de pólvora e estrela sobrepostos não são suportados.

**O gatilho é um clique direito.** Arremessar e acertar não são gatilhos, porque nenhuma chave de item os modela. `cooldown` é a chave de item habitual e aplica-se depois de um lançamento. Um foguete com `explosions` fere as criaturas próximas exatamente como um foguete vanilla, e com uma lista vazia não causa dano. O impulso do élitro não está coberto.

### Itens derivados

*itens*

`<namespace>/items/*.json`

Um item derivado é um item próprio que funciona com base no comportamento de outro item. Indicas a base com `item`, tal como uma variante de entidade indica a sua `entity`, e o ficheiro recebe uma cópia da classe e dos campos desse item com o seu próprio nome de registo. O item base fica inalterado. A partir daí, alteras campos com `set`, fazes os métodos devolverem valores fixos com `returns` e inseres o item na coleção de um mod com `addTo`. Um item de bloco como base é registado no log e deixado de fora: copia o seu bloco com um bloco derivado, ver abaixo. O item obtém o seu modelo de `assets/<ns>/models/item/<name>.json`, como qualquer outro item.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "set": {
    "maxDamage": 2000,
    "efficiency": 9.0,
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true,
    "getRarity": "EPIC"
  }
}
```

| Chave         | Obrigatório | Valor                                            | Predefinição | O que faz                                                                                                                              |
| ------------- | ----------- | ------------------------------------------------ | ------------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | sim         | `<mod>:<item>`                                   |              | O item a copiar. Tem de estar registado quando o item derivado carrega, por isso usa `requires` para uma mod que o fornece             |
| `set`         | não         | objeto de caminho de campo com pontos para valor | nenhum       | Escreve os campos da cópia. Ver `set` abaixo                                                                                           |
| `returns`     | não         | objeto de nome de método para constante          | nenhum       | Faz os métodos da cópia devolverem uma constante. Ver `returns` abaixo                                                                 |
| `calls`       | não         | objeto de nome de método para script             | nenhum       | Executa um script quando um método é chamado. Ver `calls` abaixo                                                                       |
| `addTo`       | não         | `<fully.qualified.Class>.<member>`               | nenhum       | Acrescenta o novo item a uma coleção estática de outra classe. Ver `addTo` abaixo                                                      |
| `name`        | não         | texto                                            | nenhum       | O nome apresentado, como nas variantes de entidade. Uma entrada `returns` para `getItemStackDisplayName` tem prioridade, e o log avisa |
| `creativeTab` | não         | nome do separador                                | nenhum       | O separador em que aparece                                                                                                             |
| `requires`    | não         | lista de ids de mods                             | nenhum       | Deixa o item de fora quando uma mod listada não está carregada                                                                         |
| `inherits`    | não         | o ficheiro do item pai                           | nenhum       | Recebe as chaves do pai. O `set` do filho substitui por inteiro o do pai, não é fundido                                                |

Estas chaves mantêm o seu significado habitual num item derivado: `bauble`, `wornEffects`, `wornAttributes`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` e `needs`. Um item derivado com `cooldown`, `firework`, `runs`, `script`, `scriptFile` ou `needs` executa-as num clique direito, no ar ou sobre um bloco, depois do uso próprio do item base, e um script que devolva `"cancel"` salta a recarga.

Estas chaves não fazem nada num item derivado, porque pertencem a uma classe de item RDPL que a cópia não tem. Cada uma presente fica registada no log uma vez e é ignorada: `type`, `variants`, `rolls`, `rollStore`, `locates`, `sleepingBag`, `container`, `containerItem`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket` e `passesTurn`. O efeito delas, quando existe, já está no item base, ou escreve-o com `set` e `returns`.

#### Dar nome a campos e métodos

Os campos e métodos escrevem-se com os nomes vanilla legíveis, não com os ofuscados: `maxDamage`, `efficiency`, `getRarity`. O nome é procurado primeiro na classe do item base, depois em cada superclasse acima dela, e usa-se a primeira correspondência.

Um método que existe com várias listas de parâmetros tem de ser indicado com os tipos dos parâmetros entre parênteses, usando nomes simples de classes e sem espaços: `getItemStackDisplayName(ItemStack)`, ou `name(type,type)` para dois parâmetros. Basta um nome simples quando só um método o tem. Se o nome for ambíguo, o log lista as opções. Um nome que não corresponde a nada é registado no log e essa entrada é ignorada.

#### `set`

`set` é um objeto de caminhos de campos com pontos para valores. `"maxDamage": 2000` escreve o campo `maxDamage` na cópia. `"toolMaterial.enchantability": 30` entra no objeto que `toolMaterial` guarda e escreve lá. Os campos estáticos nunca são escritos, porque todos os itens partilhariam a alteração.

| Valor JSON          | Tipo do campo                                         | Notas                                                                                              |
| ------------------- | ----------------------------------------------------- | -------------------------------------------------------------------------------------------------- |
| número              | `int`, `long`, `short`, `byte`, `float`, `double`     | Apenas números inteiros para os tipos inteiros, e o valor tem de caber no tipo                     |
| `true`, `false`     | `boolean`                                             |                                                                                                    |
| texto               | `String`, `char`                                      | Um `char` aceita um texto de um só carácter                                                        |
| texto               | um enum                                               | Um nome de constante, em maiúsculas ou minúsculas                                                  |
| texto               | `ResourceLocation`                                    | `mod:name`                                                                                         |
| texto               | `ItemStack`                                           | Um stack escrito como os ficheiros de pacote o escrevem noutros sítios. Não pode ficar vazio       |
| texto               | uma entrada de registo como `Item`, `Block`, `Potion` | O nome de registo. Tem de estar registada                                                          |
| lista               | um array, ou uma `List`, `Set` ou `Collection`        | Cada elemento segue esta tabela. Um campo de coleção é substituído por inteiro, nunca acrescentado |
| objeto              | qualquer outro objeto                                 | Um objeto aninhado, ver abaixo                                                                     |
| texto `<ns>:<item>` | qualquer outro objeto                                 | Reutiliza o objeto que esse item derivado construiu no mesmo caminho, ver abaixo                   |

**Objetos aninhados.** Um objeto JSON em `set` tem as mesmas três chaves do ficheiro: `set`, `returns` e `addTo`. Altera uma cópia do objeto que o campo guarda, por isso o item base e tudo o que partilhe esse objeto mantêm o original. É cópia na escrita: só são copiados os objetos ao longo de um caminho que escreves, e cada outro campo continua a apontar para o mesmo objeto que a base.

Um material de ferramenta ou de armadura é copiado como uma nova constante de enum, mantendo o item de reparação. Qualquer outro enum como objeto aninhado é recusado, tal como um objeto de um pacote `java.`. Arrays e coleções não são percorridos: um caminho não pode passar por eles, e um campo de coleção é substituído por inteiro a partir de um array JSON.

Um texto `"<ns>:<item>"` no lugar de um objeto reutiliza o objeto desse item derivado no mesmo caminho. Dois itens derivados podem assim partilhar um material, e o que é nomeado é construído primeiro.

**O que os construtores já tinham copiado.** `ItemTool`, `ItemSword` e `ItemArmor` leem o seu material uma vez no construtor e guardam os números nos seus próprios campos. Alterar o material aninhado não muda esses. Define-os no item: `maxDamage`, `efficiency`, `attackDamage`, `damageReduceAmount`, `toughness`, e o nível de colheita dentro de `toolClasses`. Um material aninhado só altera o que é lido dele mais tarde: a encantabilidade, o item de reparação e o nome do material da ferramenta.

#### `returns`

`returns` é um objeto de nome de método para a constante que o método passa a devolver. A cópia substitui o método e devolve esse valor. Números, booleanos e textos escrevem-se diretamente. Um enum recebe o nome da constante, e um stack de itens ou uma entrada de registo recebe o seu nome como texto; estes são procurados depois de todos os itens se terem registado, por isso podem nomear um item que carrega mais tarde. Um nome que ainda não esteja registado no fim é registado no log e o comportamento base mantém-se.

Um método é recusado, e a entrada deixada de fora, quando é estático, final, private, package-private fora do pacote da base, ou não tem valor de retorno. Uma constante do tipo errado também é recusada. Um objeto aninhado em `returns` só funciona com métodos sem argumentos: é uma cópia do que o método devolve, corrigida como um objeto `set` aninhado, e a cópia é o que o método devolve.

#### `calls`

`calls` executa um script quando o jogo chama um método, em vez de devolver uma constante. As chaves nomeiam métodos como em `returns`, com os tipos dos parâmetros quando o nome é sobrecarregado. Cada valor é um script escrito como qualquer outro script do RDPL: `script` para código inline ou `scriptFile` para um ficheiro em `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "onItemRightClick": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,IBlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Nome   | O que o script recebe                                                                                                                 |
| ------ | ------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | O próprio item                                                                                                                        |
| `args` | Um array JavaScript dos argumentos do método, por ordem                                                                               |
| `rdpl` | A API de scripts. O seu mundo é o mundo entre os argumentos, se houver um, senão a Superfície, e o seu jogador é o jogador entre eles |

O valor com que o script termina passa a ser o resultado do método, convertido para o tipo de retorno: um número para um tipo numérico, `true` ou `false` para um booleano, um objeto da classe certa, ou um texto para uma pilha de itens, um enum ou uma entrada de registo, do modo como `returns` os lê. Um script que termina sem valor (`undefined`), falha ou devolve um valor do tipo errado deixa o método base correr, e o log diz isso uma vez por método. Um método sem valor de retorno é aceite aqui: o script corre no seu lugar, e o método base corre só se o script falhar.

O script corre só no servidor lógico. Quando um método é chamado num cliente, corre o método base. Um método é recusado, e a entrada deixada de fora, quando é estático, final, private, ou package-private fora do pacote da base. Quando um método é nomeado em `returns` e em `calls`, `calls` ganha e o log diz isso.

#### `addTo`

`addTo` é `<fully.qualified.Class>.<member>`. O membro é um campo estático `Collection`, ou um getter estático sem argumentos escrito com os parênteses vazios, como `com.example.Registry.items()`. Quando tudo estiver registado, o novo item é acrescentado a essa coleção se ainda não estiver nela, e só se o tipo de elemento da coleção aceitar o item. Usa-o para uma mod que mantém a sua própria lista de itens, para que a cópia seja tratada como o original.

#### O que uma cópia não recebe

Uma cópia é um objeto separado com os campos da base copiados, por isso o seguinte não se transmite:

- Verificações de identidade como `== ModItems.X`, e comparações de `getClass`. Código que testa o item base não reconhece a cópia.
- Registos associados ao item base: o seu modelo, o seu color handler, as suas entradas de ore dictionary, os seus subtipos de JEI e as suas receitas. Dá à cópia os seus próprios.
- Efeitos secundários do construtor, como um registo feito pelo construtor da base.
- Campos que não são nomeados em `set`. Os mutáveis continuam partilhados com a base, por isso uma lista ou um mapa num é a mesma lista ou mapa no outro.

Uma base com subtipos mantém-nos, com um modelo na metadata 0. Define `"hasSubtypes": false` em `set` se a cópia for um item único.

#### Ordem e requires

Um item derivado cuja base é outro item derivado, ou que reutiliza o objeto de outro, é construído depois dele. Se os itens derivados dependem uns dos outros num ciclo, todos são registados no log e deixados de fora. Um item derivado cujo `requires` não se cumpre é saltado, por isso uma base de outra mod precisa do mesmo `requires`. Um nome de item já registado é saltado.

Três coisas deixam o item inteiro de fora: falta a base, a base é um item de bloco (usa para isso um bloco derivado), ou a classe base é final. Uma classe carregada por um class loader que não consegue ver o RDPL também fica de fora.

#### Exemplo: um item de mod que guarda os seus números em campos

Algumas mods guardam os números de um item em campos simples, ou num material que o item tem. Um item derivado copia o item com esses campos, por isso uma variante não precisa de código. Copia o item e usa `set` para definir os campos que queres. Os nomes abaixo são um exemplo: `othermod`, `power_blade` e os nomes dos campos ocupam o lugar dos de uma mod real.

`data/mypack/items/power_blade_plus.json`

```json
{
  "item": "othermod:power_blade",
  "requires": ["othermod"],
  "name": "Power Blade+",
  "set": {
    "maxDamage": 3000,
    "attackDamage": 9.0,
    "toolMaterial": "DIAMOND",
    "repairStack": "othermod:steel_ingot:0"
  }
}
```

| Entrada        | O que muda                                                                                           |
| -------------- | ---------------------------------------------------------------------------------------------------- |
| `maxDamage`    | Um campo inteiro                                                                                     |
| `attackDamage` | Um campo decimal                                                                                     |
| `toolMaterial` | Um campo que guarda um material de ferramenta. É um enum, por isso o texto é o nome de uma constante |
| `repairStack`  | Um campo `ItemStack`, escrito como `mod:item` ou `mod:item:meta`                                     |

O item base mantém os seus próprios números. Põe o ícone da cópia em `assets/mypack/textures/items/power_blade_plus.png` e o modelo em `assets/mypack/models/item/power_blade_plus.json`. Uma cópia não recebe nenhuma das receitas nem das entradas do dicionário de minérios da base, por isso dá-lhe as suas.

#### Blocos derivados

`<namespace>/blocks/*.json`

Um bloco derivado é um bloco próprio que funciona com base no comportamento de outro bloco. Funciona como um item derivado, com `block` em vez de `item`: o ficheiro recebe uma cópia da classe e dos campos do bloco base sob o seu próprio nome de registo, e o bloco base fica inalterado. Um ficheiro em `blocks/` com uma chave `block` é lido como um bloco derivado. O bloco desenha-se com os blockstates e modelos do bloco base, e o item de um bloco derivado é uma cópia do item de bloco base com o mesmo nome de registo, e mostra o modelo do item base. Uma base sem item dá um bloco derivado sem item.

```json
{
  "block": "minecraft:stone",
  "name": "Hard Stone",
  "set": { "blockHardness": 12.0, "blockResistance": 60.0, "lightValue": 4 }
}
```

| Chave         | Obrigatório | Valor                                           | Predefinição | O que faz                                                                                                                  |
| ------------- | ----------- | ----------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------- |
| `block`       | sim         | `<mod>:<block>`                                 |              | O bloco a copiar. Tem de estar registado quando o bloco derivado carrega, por isso usa `requires` para o mod que o fornece |
| `set`         | não         | objeto de caminho de campo com ponto para valor | nenhum       | Escreve campos da cópia, como `set` num item derivado                                                                      |
| `returns`     | não         | objeto de nome de método para constante         | nenhum       | Faz os métodos da cópia devolverem uma constante, como `returns` num item derivado                                         |
| `calls`       | não         | objeto de nome de método para script            | nenhum       | Executa um script quando o jogo chama um método da cópia, como `calls` num item derivado                                   |
| `addTo`       | não         | `<fully.qualified.Class>.<member>`              | nenhum       | Acrescenta o novo bloco a uma coleção estática de outra classe, como `addTo` num item derivado                             |
| `name`        | não         | texto                                           | nenhum       | O nome apresentado. Uma entrada `returns` para `getLocalizedName()` tem prioridade sobre ele                               |
| `creativeTab` | não         | nome de separador                               | nenhum       | O separador em que aparece                                                                                                 |
| `requires`    | não         | array de ids de mod                             | nenhum       | Exclui o bloco quando um mod listado não está carregado                                                                    |
| `inherits`    | não         | o ficheiro de bloco pai                         | nenhum       | Recebe as chaves do pai. Um `set` do filho substitui o do pai por inteiro, não é fundido                                   |

Os nomes de campos e métodos, os objetos aninhados e as regras do que uma cópia não recebe são os de um item derivado acima. Um nome de bloco já registado é saltado. Um bloco derivado não precisa de ficheiros de modelo próprios, e uma receita ou entrada do dicionário de minérios da base não é copiada.

Uma cópia de um bloco `container` ou detetor do pacote comporta-se como a sua base, mas as ligações de contentor não são transferidas: ficam com a base. Uma cópia de detetor dispara o nome de detetor da base. O log avisa sobre as duas situações.

`calls` num bloco derivado nomeia métodos da classe do bloco pelos seus nomes em runtime, com os tipos dos parâmetros quando o nome é sobrecarregado, e cada valor é um script, exatamente como num item derivado. O bloco abaixo responde a um clique com o botão direito e define a sua própria dureza a partir de um script.

```json
{
  "block": "minecraft:stone",
  "name": "Script Stone",
  "calls": {
    "onBlockActivated": { "script": "rdpl.actionbar('Clicked'); true" },
    "getBlockHardness(IBlockState,World,BlockPos)": { "script": "4.5" }
  }
}
```

| Nome   | O que o script recebe                                                                                                                                                                   |
| ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | O bloco derivado                                                                                                                                                                        |
| `args` | Um array JavaScript dos argumentos do método, por ordem                                                                                                                                 |
| `rdpl` | A API de scripts. O seu mundo é o mundo entre os argumentos (um `World`, ou um `IBlockAccess` que seja um mundo) se existir, senão a Superfície, e o seu jogador é o jogador entre eles |

O resultado é convertido para o tipo de retorno do método, e um script que devolve `undefined`, falha ou devolve o tipo errado deixa o método base correr, como num item derivado. O script corre só no servidor lógico; uma chamada feita num cliente corre o método base.

#### Mensagens do log

`{}` representa um nome ou valor que o log preenche. Num bloco derivado, as linhas que dizem `Derived item {}` passam a dizer `Derived block {}`.

| Mensagem                                                                                                                  | O que significa                                                                                |
| ------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` em falta ou não é um nome de item                                                       |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set` ou `returns` não é um objeto                                                             |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Uma chave da lista acima está num item derivado                                                |
| `An item named {} is already registered, skipping the pack definition`                                                    | O nome de registo já está ocupado                                                              |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | O item base não existe, acrescenta `requires` para a sua mod                                   |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | A base é um item de bloco                                                                      |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | A classe base é final                                                                          |
| `Derived item {} is based on {}, which is loaded by a class loader that cannot see RDPL, so it cannot be copied`          | A classe base vem de um class loader que o RDPL não alcança                                    |
| `Could not make a class for derived item {}`                                                                              | A classe da cópia não foi definida, segue o stack trace                                        |
| `Derived item {} could not be made, leaving it out`                                                                       | Outro erro parou o item, segue o stack trace                                                   |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Um ciclo através de bases ou objetos reutilizados, cada item do ciclo é deixado de fora        |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` e uma entrada `getItemStackDisplayName` em `returns` estão ambos definidos              |
| `{} has no field named {}`                                                                                                | Um caminho em `set` não nomeia campo nenhum                                                    |
| `{} has no method named {}`                                                                                               | Um nome em `returns` ou `calls` não corresponde a nenhum método                                |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Um método sobrecarregado precisa de `name(type,type)`                                          |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Duas chaves de `returns` nomeiam o mesmo método                                                |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | O método é recusado: é estático, final, private, package-private, ou não devolve nada          |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | A constante é do tipo errado para o método                                                     |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Um stack ou entrada de registo em `returns` nomeia algo que nunca foi registado                |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Um objeto aninhado num método com parâmetros                                                   |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | Não há objeto de origem para copiar                                                            |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | O método é recusado: é estático, final, private ou package-private                             |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | O valor de `calls` não é um objeto com um único `script` ou `scriptFile`                       |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Um método está nomeado em `returns` e em `calls`, e só o script corre                          |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Duas chaves de `calls` nomeiam o mesmo método                                                  |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | O script não compilou ou lançou um erro, registado uma vez por método                          |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | O valor não pode ser convertido para o tipo de retorno do método, registado uma vez por método |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | O método devolveu null na base                                                                 |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | Chamar o método na base falhou                                                                 |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | Escrever um campo falhou, segue a causa                                                        |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Um caminho passa por um campo que é null                                                       |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | O caminho termina num campo estático                                                           |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Um objeto aninhado num campo que é null                                                        |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | O valor não cabe no tipo do campo, ver a tabela de valores                                     |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Um objeto reutilizado não existe nesse caminho                                                 |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Um caminho ou objeto aninhado entra num array ou coleção                                       |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Um enum que não é material, ou um objeto `java.`, como objeto aninhado                         |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Um objeto aninhado tem uma chave diferente de `set`, `returns` e `addTo`                       |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Um `set` ou `returns` aninhado não é um objeto                                                 |
| `Could not make a material named {} for derived item {}`                                                                  | A cópia do material de ferramenta ou de armadura falhou                                        |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` não tem classe nem membro                                                              |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | O membro não foi encontrado                                                                    |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | O membro não é uma coleção                                                                     |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | O tipo de elemento da coleção não aceita o item                                                |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` falhou, por exemplo a classe não existe                                                |
| `Registered {} derived item(s) from packs`                                                                                | A linha de resumo, com o número de itens criados                                               |
| `Derived block {} is based on {}, which nothing registers, leaving it out`                                                | O bloco base não existe, acrescenta `requires` para o seu mod                                  |
| `A block named {} is already registered, skipping the pack definition`                                                    | O nome de registo do bloco já está ocupado                                                     |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | O nome de registo de um bloco derivado já está ocupado por um item                             |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | O bloco base não tem item, por isso o bloco derivado não tem nenhum                            |
| `Registered {} derived block(s) from packs`                                                                               | A linha de resumo, com o número de blocos criados                                              |

### Chaves de variantes de itens

*itens*

| Chave        | Obrigatório | Valor                                    | Predefinição | O que faz                                                                                                                                                                                                          |
| ------------ | ----------- | ---------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `meta`       | sim         | 0 a 15                                   |              | O valor de metadados que esta variante reivindica                                                                                                                                                                  |
| `maxSize`    | não         | 1 a 64                                   | `64`         | Tamanho da pilha                                                                                                                                                                                                   |
| `rarity`     | não         | `common`, `uncommon`, `rare`, `epic`     | `common`     | Cor do nome na dica                                                                                                                                                                                                |
| `healAmount` | food, drink | número inteiro, meias coxas              | `0`          | Fome restaurada                                                                                                                                                                                                    |
| `saturation` | food, drink | número decimal                           | `0.0`        | Saturação restaurada                                                                                                                                                                                               |
| `oreDict`    | não         | lista de nomes do dicionário de minérios | nenhum       | Nomes do dicionário de minérios com que esta variante é registada                                                                                                                                                  |
| `potion`     | food, drink | `potion,duration,amplifier`              | nenhum       | Um efeito aplicado quando a variante é comida ou bebida. Uma quarta parte, `true`, torna-o ambiente. Um efeito benéfico é indicado na dica                                                                         |
| `potions`    | food, drink | lista de objetos                         | nenhum       | Vários efeitos aplicados quando a variante é comida ou bebida, cada um com `potion` (um nome de efeito), `duration` (ticks, `200`), `amplifier` (`0`) e `chance` (percentagem, `100`; cada entrada sorteia por si) |

### Armas

*itens*

Um item pode chegar mais longe do que os `3.0` blocos do jogo, ferir as criaturas à volta do seu alvo ou percorrer uma sequência de golpes. As chaves ficam no ficheiro do item, junto a `attackSpeed`. O exemplo omite as outras chaves.

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 6.0, "width": 1.5 } }
    ]
  }
}
```

`attackReach` é o alcance de um golpe com o item na mão principal, em blocos, acima de `0` e no máximo `64`. Vale também para o clique direito em criaturas. O modo criativo mantém o seu alcance extra por cima, e um bloco só é alcançado até onde o jogo permite.

`sweep` fere as outras criaturas à volta do alvo quando um golpe acerta com força total, isto é, acima de 90% do tempo de recarga do ataque. Aceita estas chaves:

| Chave    | Obrigatório | Valor                          | Predefinição | O que faz                                        |
| -------- | ----------- | ------------------------------ | ------------ | ------------------------------------------------ |
| `shape`  | não         | `box`, `arc`, `line`, `circle` | `box`        | A forma que escolhe as criaturas. Ver abaixo     |
| `reach`  | não         | número decimal, de 0.1 a 64    | `3.0`        | Até onde a forma chega, em blocos                |
| `angle`  | não         | número decimal, de 1 a 360     | `90.0`       | Em `arc`, a abertura do leque em graus           |
| `width`  | não         | número decimal, de 0.1 a 64    | `1.0`        | Em `line`, a largura da faixa em blocos          |
| `damage` | não         | número decimal, de 0 a 10      | `0.5`        | A parte do dano do golpe que cada criatura sofre |

- `box` é o golpe em área do próprio jogo: criaturas ao lado do alvo, a no máximo `attackReach` blocos do jogador, o do item (`3.0` sem ele). As outras chaves são ignoradas.
- `arc` é um leque à frente do jogador, com `angle` graus de abertura e `reach` blocos de comprimento, para criaturas mais ou menos à altura do jogador.
- `line` é uma faixa de `width` blocos de largura ao longo da linha de visão do jogador, com `reach` blocos de comprimento.
- `circle` são todas as criaturas a no máximo `reach` blocos do jogador, mais ou menos à sua altura, à frente ou atrás.

`combo` faz os golpes dados com no máximo `window` ticks entre si percorrerem `steps`, um passo por golpe, e recomeçarem depois do último:

| Chave    | Obrigatório | Valor                              | Predefinição | O que faz                                                          |
| -------- | ----------- | ---------------------------------- | ------------ | ------------------------------------------------------------------ |
| `window` | não         | número inteiro, ticks, no mínimo 1 | `30`         | O maior intervalo entre dois golpes que ainda conta como sequência |
| `steps`  | sim         | lista de passos                    |              | Um passo por golpe. Pelo menos um                                  |

Cada passo aceita estas chaves:

| Chave    | Obrigatório | Valor                      | Predefinição      | O que faz                                                             |
| -------- | ----------- | -------------------------- | ----------------- | --------------------------------------------------------------------- |
| `damage` | não         | número decimal, de 0 a 100 | `1.0`             | Multiplica o dano do golpe antes da armadura                          |
| `sweep`  | não         | objeto                     | o `sweep` do item | Substitui o `sweep` do item neste golpe, com as mesmas chaves de cima |

Só um golpe com força total avança um combo ou varre. Um golpe mais fraco reinicia o combo e não recebe nem o dano do passo nem uma varredura. O progresso fica guardado por jogador na memória e nunca é gravado. Sair do jogo, trocar de item ou deixar esgotar `window` reinicia-o. Uma varredura nunca fere o jogador, o alvo, aliados, espectadores nem suportes de armadura marcadores, e cada criatura sofre `damage` vezes o golpe depois do multiplicador do passo. Um golpe cujo dano base não supera o último dano do alvo é descartado pela resistência a dano antes de o multiplicador do passo ser aplicado, pelo que um passo não o pode aumentar; isto só importa com velocidade de ataque de 2 ou mais.

`fireSeconds` põe o alvo em chamas durante esse número de segundos em cada golpe do item que acerta, em segundos inteiros, `0` ou mais. `fireSkips` lista os mobs que nunca incendeia, por id ou tipo (`"fireSkips": ["#skeleton"]` com um `finisher` em esqueletos), e escreve-se como `finisher.targets`; sem `fireSeconds` não faz nada, e o log diz isso.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` lista efeitos que são sorteados em cada golpe que acerta. Cada entrada sorteia o seu próprio `chance` uma vez por golpe. A poção vai para o alvo; com um `radius` acima de 0 vai também para todas as criaturas a essa distância em blocos do alvo, nunca para o jogador, colegas de equipa, espectadores ou suportes de armadura marcadores. `extraDamage` soma-se ao golpe no alvo e é causado separadamente a cada uma dessas criaturas, por isso o alvo nunca é atingido duas vezes. O dano de área não volta a acionar o item. `swept` dá também a poção a todas as criaturas que um `sweep` tenha ferido.

| Chave         | Obrigatório | Valores                          | Predefinição | Significado                                                                                            |
| ------------- | ----------- | -------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------ |
| `potion`      | não         | id de poção                      | nenhum       | O efeito a aplicar. Omita-o para causar só dano; uma entrada sem `potion` nem `extraDamage` é ignorada |
| `duration`    | não         | número inteiro, ticks, 1 ou mais | `100`        | Quanto tempo dura o efeito                                                                             |
| `amplifier`   | não         | inteiro, 0 ou mais               | `0`          | O nível do efeito menos um                                                                             |
| `chance`      | não         | decimal, 0 a 1                   | `1.0`        | Probabilidade por golpe que acerta                                                                     |
| `radius`      | não         | decimal, 0 a 16                  | `0`          | `0` significa apenas o alvo                                                                            |
| `extraDamage` | não         | decimal, 0 a 100                 | `0`          | Somado ao golpe, e causado a cada criatura no raio                                                     |
| `swept`       | não         | `true` ou `false`                | `false`      | Aplica também a poção às criaturas que um `sweep` atingiu                                              |
| `particles`   | não         | nome de partícula                | nenhum       | Partículas em cada criatura afetada, visíveis por todos os clientes                                    |
| `sound`       | não         | id de som                        | nenhum       | Tocado uma vez no alvo                                                                                 |

`unbreakable` remove a durabilidade do item, por isso nunca se desgasta e não mostra barra. `noBlockBreak` impede que um bloco se parta enquanto o item está na mão principal, em sobrevivência e criativo. Ambos funcionam nos itens RDPL e nos itens derivados.

`finisher` acrescenta um golpe de acabamento depois de o golpe do próprio jogo acertar. O golpe do jogo fica inteiro: o recuo, a varredura e o desgaste da durabilidade, e a morte continua a ser creditada ao jogador, por isso a experiência e os drops de morte por jogador chegam como de costume. No fim do tick do servidor, cada alvo que ainda está vivo tem o tempo de recarga de dano limpo, recebe a vida e o dano do acabamento, e é empurrado. Um alvo que morreu, foi descarregado ou foi removido até lá é ignorado.

```json
{
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Chave        | Obrigatória | Valor                                    | Padrão    | O que faz                                                                                                                                                                  |
| ------------ | ----------- | ---------------------------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | sim         | lista de ids de entidade                 |           | Os mobs que recebem o golpe de acabamento. Lista cada esqueleto pelo id; as espécies `#monster`, `#creature`, `#ambient`, `#water_creature` e `#skeleton` também funcionam |
| `health`     | não         | float acima de 0                         | nenhum    | Primeiro define a vida do alvo como este valor                                                                                                                             |
| `damage`     | não         | float acima de 0                         | nenhum    | Depois causa este dano fixo, sem atacante                                                                                                                                  |
| `damageType` | não         | nome de fonte de dano                    | `generic` | A fonte desse dano: `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor`, `generic`, `fireworks`, ou qualquer outro nome                                  |
| `push`       | não         | `{ "horizontal": 0.0, "vertical": 0.0 }` | `0`, `0`  | Um impulso lateral aleatório até `horizontal` para qualquer lado e um impulso para cima até `vertical`, cada um de 0 a 64                                                  |

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` funciona em itens `tool`. Manter o uso premido carrega, e largar lança o jogador na direção em que olha, em função do tempo que o manteve (até `maxTicks`); largar antes de `minTicks` não faz nada. Carregar abranda o andar, tal como puxar um arco. `landingSlam` funciona em qualquer item com chaves de arma: enquanto o item está na mão principal, conta-se o tempo passado no ar, e ao aterrar após pelo menos `minAirTicks` cada criatura dentro de `radius` blocos, exceto o jogador, os companheiros de equipa, os espetadores e os suportes de armadura marcadores, é ferida por `damage` vezes o tempo no ar sobre `fullAirTicks` (no máximo 1), recebe a poção, é empurrada e erguida. Um salto normal dá cerca de 12 ticks no ar, por isso convém manter `minAirTicks` acima disso, a menos que todos os saltos devam esmagar. As duas chaves são independentes.

| Chave                      | Obrigatório | Valores                     | Predefinição | Significado                                                                               |
| -------------------------- | ----------- | --------------------------- | ------------ | ----------------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | não         | inteiro, 0 ou mais          | `10`         | Ticks a manter premido antes de largar lançar                                             |
| `chargeLeap.maxTicks`      | não         | inteiro, 1 ou mais          | `40`         | Ticks a manter premido para o lançamento total; abaixo de `minTicks` sobe para `minTicks` |
| `chargeLeap.upward`        | não         | decimal, 0 a 8              | `1.25`       | Velocidade para cima com carga total                                                      |
| `chargeLeap.forward`       | não         | decimal, 0 a 8              | `1.0`        | Velocidade para a frente com carga total                                                  |
| `chargeLeap.cooldown`      | não         | inteiro em ticks, 0 ou mais | `0`          | Tempo de recarga do item após um lançamento                                               |
| `chargeLeap.onGround`      | não         | `true` ou `false`           | `true`       | A carga começa e lança-se apenas com o jogador de pé no chão                              |
| `landingSlam.radius`       | não         | decimal, 0,5 a 32           | `6`          | Blocos à volta do jogador                                                                 |
| `landingSlam.damage`       | não         | decimal, 0 a 1000           | `0`          | Dano com tempo total no ar                                                                |
| `landingSlam.minAirTicks`  | não         | inteiro, 1 ou mais          | `5`          | Tempo no ar necessário para um esmagamento                                                |
| `landingSlam.fullAirTicks` | não         | inteiro, 1 ou mais          | `35`         | Tempo no ar para dano total; abaixo de `minAirTicks` sobe para ele                        |
| `landingSlam.potion`       | não         | id de poção                 | nenhum       | Efeito dado a cada criatura atingida                                                      |
| `landingSlam.duration`     | não         | inteiro em ticks, 1 ou mais | `100`        | Duração do efeito                                                                         |
| `landingSlam.amplifier`    | não         | inteiro, 0 ou mais          | `0`          | O nível do efeito menos um                                                                |
| `landingSlam.knockback`    | não         | decimal, 0 a 16             | `0`          | Recuo para longe do jogador; a resistência a recuo reduz-o                                |
| `landingSlam.lift`         | não         | decimal, 0 a 4              | `0`          | Empurrão para cima em cada criatura                                                       |
| `landingSlam.particles`    | não         | nome de partícula           | nenhum       | Partículas aos pés do jogador, visíveis por todos os clientes                             |
| `landingSlam.sound`        | não         | id de som                   | nenhum       | Tocado uma vez aos pés do jogador                                                         |

## Fluidos

*blocos e itens*

`<namespace>/fluids/*.json`

O caminho do ficheiro é o nome de registo do fluido, a menos que `name` o substitua.

```json
{
  "name": "molten_ruby",
  "still": "mypack:blocks/molten_ruby_still",
  "flow": "mypack:blocks/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:blocks/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "isFinite": false,
  "requires": ["mypack"],
  "block": {
    "material": "lava",
    "flammability": 0,
    "fireSpread": 0,
    "quantaPerBlock": 8,
    "potions": ["minecraft:wither,200,0"]
  }
}
```

| Chave         | Obrigatório | Valor                                         | Predefinição             | O que faz                                                                                                                                                                                                                                                                                                                                                                       |
| ------------- | ----------- | --------------------------------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | não         | texto                                         | o nome do ficheiro       | O nome de registo do fluido                                                                                                                                                                                                                                                                                                                                                     |
| `still`       | não         | caminho de textura                            | água parada do vanilla   | Textura do fluido parado                                                                                                                                                                                                                                                                                                                                                        |
| `flow`        | não         | caminho de textura                            | água a correr do vanilla | Textura do fluido a correr                                                                                                                                                                                                                                                                                                                                                      |
| `color`       | não         | cor hexadecimal                               | nenhum                   | Cor aplicada a essas texturas                                                                                                                                                                                                                                                                                                                                                   |
| `bucket`      | não         | booleano                                      | `true`                   | `true`: regista um balde para ele. `false`: não é registado nenhum balde                                                                                                                                                                                                                                                                                                        |
| `luminosity`  | não         | 0 a 15                                        | `0`                      | Luz emitida                                                                                                                                                                                                                                                                                                                                                                     |
| `density`     | não         | número inteiro                                | `1000`                   | Negativa flutua para cima, como um gás                                                                                                                                                                                                                                                                                                                                          |
| `temperature` | não         | número inteiro, kelvin                        | `300`                    | A água é 300, a lava 1300                                                                                                                                                                                                                                                                                                                                                       |
| `viscosity`   | não         | número inteiro                                | `1000`                   | Quão devagar flui. A água é 1000, a lava 6000                                                                                                                                                                                                                                                                                                                                   |
| `gaseous`     | não         | booleano                                      | `false`                  | `true`: tratado como um gás. `false`: não é                                                                                                                                                                                                                                                                                                                                     |
| `creativeTab` | não         | nome do separador                             | nenhum                   | O separador em que o balde aparece. O bloco do fluido vai no mesmo separador; um separador indicado aqui que nenhum ficheiro define é criado                                                                                                                                                                                                                                    |
| `rarity`      | não         | `common`, `uncommon`, `rare`, `epic`          | `common`                 | A raridade do fluido                                                                                                                                                                                                                                                                                                                                                            |
| `overlay`     | não         | caminho de textura                            | nenhum                   | Textura desenhada num lado do fluido que assenta contra uma face sólida, como vidro                                                                                                                                                                                                                                                                                             |
| `fillSound`   | não         | nome de som                                   | o som de encher balde    | Tocado quando o fluido é recolhido. Um som que não existe é registado no log e usa-se a predefinição                                                                                                                                                                                                                                                                            |
| `emptySound`  | não         | nome de som                                   | o som de esvaziar balde  | Tocado quando o fluido é despejado, com a mesma alternativa                                                                                                                                                                                                                                                                                                                     |
| `isFinite`    | não         | booleano                                      | `false`                  | `true`: o fluido no mundo tem uma quantidade fixa que se espalha e se dilui em vez de correr a partir de uma fonte. Das definições de `block`, aplicam-se `potions`, `quantaPerBlock` e a velocidade do fluxo, mas as outras regras em [Fluxo](#fluxo), [Criaturas](#criaturas), [Itens no chão](#itens-no-chão) e [Reações](#reações) não lhe chegam. `false`: um fluido comum |
| `block`       | não         | objeto ou `false`                             |                          | `false`: o fluido não recebe bloco no mundo, ver abaixo. Um objeto: o bloco do fluido. `material` (`water`), `flammability` (`0`), `fireSpread` (`0`), `quantaPerBlock` (`0`), `potions` (nenhum, uma lista de efeitos dados a tudo o que estiver nele, cada um escrito como `potion,duration,amplifier` com uma quarta parte opcional `true` para um efeito ambiente)          |
| `requires`    | não         | lista de ids de mods ou namespaces de pacotes | nenhum                   | O ficheiro é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                       |

Um fluido com `"block": false` não tem bloco no mundo. Serve para tanques, receitas e baldes, e o seu balde não pode ser despejado. Deixar `block` de fora, ou escrever um objeto, comporta-se como antes.

```json
{
  "name": "mist",
  "block": false,
  "still": "mypack:blocks/mist_still",
  "flow": "mypack:blocks/mist_flow"
}
```

### Fluxo

As chaves de fluxo ficam em `block`, ao lado de `material`. Uma chave omitida mantém o valor do próprio fluido, por isso um fluido sem nenhuma delas flui como flui hoje.

```json
{
  "name": "acid",
  "block": {
    "material": "lava",
    "flowTicks": 10,
    "spread": 5,
    "infinite": false,
    "byDimension": [
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true },
      { "dimensions": ["overworld"], "environments": ["storm"], "flowTicks": 20 }
    ]
  }
}
```

| Chave         | Obrigatória | Valor           | Padrão                       | O que faz                                                                                                                                                                                                                                                                                                                                                           |
| ------------- | ----------- | --------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | não         | int, 1 ou mais  | a partir de `viscosity`      | Ticks entre os passos do fluxo. Tem prioridade sobre `viscosity` só para o fluxo                                                                                                                                                                                                                                                                                    |
| `spread`      | não         | int, de 1 a 15  | a partir de `quantaPerBlock` | Blocos que uma fonte alcança para os lados. Tem prioridade sobre `quantaPerBlock`. As versões modernas param em 7 e registam um aviso                                                                                                                                                                                                                               |
| `infinite`    | não         | booleano        | `false`                      | `true`: duas fontes ao lado de um bloco a correr, com sólido ou uma fonte para além dele, criam uma nova fonte. `false`: não criam nenhuma                                                                                                                                                                                                                          |
| `byDimension` | não         | lista de linhas | nenhum                       | A primeira linha cujas `dimensions` coincidirem, e cujas `environments` coincidirem quando as define, ganha. Cada linha exige `dimensions` e pode definir `environments`, `flowTicks`, `spread` e `infinite`. Uma chave omitida volta ao valor do fluido                                                                                                            |
| `rain`        | não         | objeto          | nenhum (desligado)           | Transforma um bloco de fluxo deste fluido numa fonte enquanto chove sobre ele, a céu aberto, num bioma com chuva. Os mesmos membros que `rain` num ficheiro de regras de fluidos (`biomes`, `dimensions`, `chance`, `maxLevel`, `minHeight`, `maxHeight`, `seaLevel`, `inClaims`), com `maxLevel` até 15. Funciona para fluidos cujo `material` é `water` ou `lava` |
| `infiniteIn`  | não         | objeto          | nenhum                       | `biomes` e/ou `dimensions`: onde duas fontes ao lado de um bloco a correr criam uma nova fonte mesmo com `infinite` a `false`. Acrescenta-se a `infinite`, nunca o retira                                                                                                                                                                                           |

### Criaturas

As chaves de criatura ficam em `block.creatures` e aplicam-se às entidades vivas no fluido. Uma chave omitida mantém o que o material do fluido faz hoje.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| Chave         | Obrigatória | Valor            | Padrão                                               | O que faz                                                                                                                                                                                                                                                        |
| ------------- | ----------- | ---------------- | ---------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | não         | float            | nenhum, 4 na lava                                    | Dano a cada tick de `damageEvery`. Num material lava, definir `damage` ou `fireSeconds` desliga a queimadura de lava embutida, por isso estas chaves decidem sozinhas                                                                                            |
| `damageEvery` | não         | int, 1 ou mais   | `20`                                                 | Ticks entre os golpes, contados pelo contador de ticks da entidade                                                                                                                                                                                               |
| `damageType`  | não         | texto            | `generic`                                            | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor` ou `generic`. Na 1.12.2, qualquer outro nome cria uma fonte de dano com esse nome. As versões modernas aceitam um id de tipo de dano, e um id desconhecido regista um erro e usa `generic` |
| `fireSeconds` | não         | int, 0 ou mais   | `0`, ou 15 na lava                                   | Põe a entidade em chamas durante este número de segundos. As entidades imunes ao fogo saltam isto                                                                                                                                                                |
| `drown`       | não         | booleano         | `true` na água, senão `false`                        | `true`: o ar acaba com a cabeça no fluido, e a barra de ar aparece. `false`: não acaba                                                                                                                                                                           |
| `swim`        | não         | booleano         | `true` na água, senão `false`                        | `true`: movimento de nado. Também apaga o fogo e zera a distância de queda, como a água faz. `false`: nenhum destes efeitos                                                                                                                                      |
| `push`        | não         | float, 0 ou mais | o empurrão do fluxo da água na água, senão desligado | Empurra a entidade ao longo do fluxo nesta escala. `0` é desligado                                                                                                                                                                                               |
| `drag`        | não         | float, 0 a 1     | nenhum                                               | Multiplica o movimento da entidade a cada tick. `0.6` dá a lentidão da lava em qualquer versão                                                                                                                                                                   |

### Itens no chão

As chaves de item ficam em `block.items` e aplicam-se aos itens largados caídos no fluido. Uma chave omitida mantém o que o material do fluido faz hoje.

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| Chave      | Obrigatória | Valor                | Padrão                        | O que faz                                                                                                   |
| ---------- | ----------- | -------------------- | ----------------------------- | ----------------------------------------------------------------------------------------------------------- |
| `burn`     | não         | booleano             | `true` na lava, senão `false` | `true`: dano de queimadura até o item ser destruído. `false`: sem dano de queimadura                        |
| `dissolve` | não         | float, 0 a 1         | `0`                           | Probabilidade a cada verificação de o item ser destruído. Uma verificação a cada tick em que o item se move |
| `immune`   | não         | lista de ids de item | nenhum                        | Itens que a queimadura e a dissolução deixam em paz. A deriva e a flutuação ainda os movem                  |
| `drift`    | não         | float                | nenhum                        | Empurrão extra ao longo do fluxo. Um fluido parado não tem fluxo, por isso a deriva não faz nada ali        |
| `buoyancy` | não         | float                | nenhum                        | Somado ao movimento para cima a cada tick. `0.05` vence a gravidade                                         |

Em 26.1.2, um item largado afunda num fluido quando nenhuma chave está definida. Ver Notas de versão.

### Reações

As reações ficam em `block.reactions` como uma lista de regras. Uma regra procura um bloco ou fluido em contacto com o fluido e muda algo quando encontra um. As regras são testadas pela ordem da lista, e no máximo uma regra dispara por verificação. Uma regra que não passa no seu `chance` deixa a seguinte tentar.

```json
{
  "block": {
    "reactions": [
      { "touching": "minecraft:water", "source": "minecraft:obsidian", "flowing": "minecraft:cobblestone", "sound": "minecraft:block.lava.extinguish", "particles": "minecraft:large_smoke" },
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt", "dimensions": ["the_nether"], "environments": ["storm"] },
      { "touching": "minecraft:tnt", "explosion": { "power": 4, "fire": false, "grief": true, "at": "touching" }, "source": "minecraft:air", "flowing": "minecraft:air" },
      { "touching": ["#minecraft:logs", "minecraft:hay_block"], "becomes": "minecraft:air", "chance": 0.1, "interval": 200, "drops": false }
    ]
  }
}
```

Os ids de bloco nestes exemplos são nomes modernos.

```json
{
  "touching": "minecraft:water",
  "becomes": "minecraft:cobblestone",
  "function": {
    "runs": "mypack:steam_puff",
    "scriptFile": "scripts/steam.js",
    "args": { "volume": 0.4 }
  }
}
```

| Chave            | Obrigatória | Valor                                                   | Padrão        | O que faz                                                                                                                                                                                                                                                                                                                                                                                   |
| ---------------- | ----------- | ------------------------------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`       | sim         | id de bloco, id de fluido, `#tag` ou uma lista destes   | nenhum        | O bloco ou fluido que a regra procura. Um id de fluido coincide tanto com a sua fonte como com os blocos a correr. Uma entrada que não nomeia nada regista um erro, e uma regra sem entrada utilizável é descartada                                                                                                                                                                         |
| `faces`          | não         | lista de `down`, `up`, `north`, `south`, `west`, `east` | todas as seis | Que lados do fluido contam. Vale a primeira coincidência, nessa ordem                                                                                                                                                                                                                                                                                                                       |
| `chance`         | não         | float, 0 a 1                                            | `1`           | Sorteado a cada verificação. Uma falha deixa a regra seguinte tentar                                                                                                                                                                                                                                                                                                                        |
| `interval`       | não         | int, 20 ou mais                                         | desligado     | Volta a verificar um contacto parado a cada tantos ticks. Sem ele, uma poça parada não reage; ver as notas abaixo                                                                                                                                                                                                                                                                           |
| `becomes`        | não         | estado de bloco                                         | nenhum        | Em que se transforma o bloco tocado                                                                                                                                                                                                                                                                                                                                                         |
| `drops`          | não         | booleano                                                | `false`       | `true`: o bloco tocado larga os seus itens quando `becomes` o substitui. `false`: não larga                                                                                                                                                                                                                                                                                                 |
| `source`         | não         | estado de bloco                                         | nenhum        | Em que se transforma este ponto quando é uma fonte. `minecraft:air` consome o fluido                                                                                                                                                                                                                                                                                                        |
| `flowing`        | não         | estado de bloco                                         | nenhum        | Em que se transforma este ponto quando está a correr                                                                                                                                                                                                                                                                                                                                        |
| `explosion`      | não         | objeto                                                  | nenhum        | Uma explosão. `power` (um float acima de 0, obrigatório), `fire` (`false`), `grief` (`true`), `at` (`touching` ou `self`, predefinido `touching`). Com `grief` a `false`, fere entidades e deixa os blocos                                                                                                                                                                                  |
| `sound`          | não         | id de som                                               | nenhum        | Tocado no ponto                                                                                                                                                                                                                                                                                                                                                                             |
| `particles`      | não         | nome de partícula                                       | nenhum        | Enviado pelo servidor no ponto                                                                                                                                                                                                                                                                                                                                                              |
| `function`       | não         | id de função ou objeto                                  | nenhum        | Executada no ponto, na sua dimensão, com nível de permissão 2, sem saída. A forma de objeto aceita `runs`, `script` ou `scriptFile`, `args` e `include`, todos opcionais. A função corre primeiro e depois o script, com `pos` e `state` ligados, como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). Um script que falha é registado e não altera nada |
| `dimensions`     | não         | lista de nomes de dimensões                             | qualquer      | A regra só é testada nestas dimensões. Os mesmos nomes de `byDimension`                                                                                                                                                                                                                                                                                                                     |
| `environments`   | não         | lista de nomes de ambientes                             | qualquer      | A regra só é testada onde um destes ambientes está ativo no fluido. Quando `dimensions` também está definido, ambos têm de coincidir                                                                                                                                                                                                                                                        |
| `respectsClaims` | não         | booleano                                                | `false`       | `true`: a reação não coloca nada num chunk com reivindicação                                                                                                                                                                                                                                                                                                                                |

Uma regra sem nenhum de `becomes`, `source`, `flowing`, `explosion`, `sound`, `particles` ou `function` é descartada com um erro.

Uma poça parada não reage a menos que uma regra defina `interval`. Sem ele, uma regra é verificada quando o fluido corre, é colocado ou um vizinho muda, o que basta para um bloco encostado a uma poça. Com `interval`, o servidor encontra os contactos parados por tick aleatório e mantém-nos numa lista de vigilância, voltando a verificar cada um a cada `interval` ticks até o contacto desaparecer. Um contacto já presente quando o mundo carrega é encontrado após cerca de 1365 ticks (68 segundos) em média. Os ticks aleatórios precisam de um jogador perto, e um `randomTickSpeed` de 0 interrompe a procura. A lista de vigilância não é guardada, por isso a procura recomeça após um reinício.

As reações usam um orçamento que se repõe a cada tick: 16 pontos por chunk e 256 por dimensão por predefinição, ambos definidos na config. Uma alteração de bloco custa 1, uma função 4 e uma explosão 16. Uma verificação acima do orçamento é tentada de novo no tick seguinte. Uma reação cujo custo é maior que o orçamento inteiro corre sozinha num chunk que ainda não gastou nada. Quando a lista de vigilância está cheia, no seu padrão de 4096 por dimensão, a verificação é descartada e um aviso é registado uma vez por sessão. A config pode subir ou descer estes limites.

Os nomes que começam por `#` são tags. Nas versões modernas coincidem com uma tag de bloco, como `#minecraft:logs`. A 1.12.2 não tem tags de bloco, por isso aí o `#` lê um nome do dicionário de minérios, e uma pequena tabela associa as tags vanilla que têm um, como `#minecraft:logs` a `logWood`. Um `#` desconhecido regista um erro e não coincide com nada.

### Regras sobre água e lava

`<namespace>/fluid_rules/*.json`

Um ficheiro aqui liga reações à água ou à lava vanilla, sem mixin. A sua chave `fluid` nomeia o fluido, `minecraft:water` ou `minecraft:lava`, e `reactions` aceita a mesma lista da tabela Reações acima. Uma regra num fluido vanilla não tem `interval`, porque a RDPL não tem um temporizador que possa usar nesses fluidos. Uma regra dispara quando um contacto é feito ou muda, e a mistura de água e lava do próprio vanilla corre primeiro, o que um pacote não consegue impedir.

```json
{
  "fluid": "minecraft:water",
  "reactions": [
    { "touching": "mypack:iron_grate", "becomes": "mypack:rusty_grate", "chance": 0.25 }
  ],
  "infinite": {
    "biomes": ["minecraft:ocean", "#RIVER"],
    "dimensions": ["overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#RIVER"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

Um fluido do pacote não precisa deste ficheiro para os seus próprios contactos. As suas `reactions` já nomeiam o fluido vanilla que encontra.

Com `rain`, a chuva transforma água pouco funda em fontes. Sempre que o vanilla escolhe uma coluna para neve ou um caldeirão num chunk carregado perto de um jogador e está a chover aí, a água a correr no topo dessa coluna, a céu aberto, pode tornar-se fonte. Quando vários ficheiros têm `rain`, decide o primeiro que corresponde à coluna.

Estas regras funcionam com `vanillaClients`. São apenas estado do servidor, por isso um cliente simples não precisa de nada do pacote. Uma regra que nomeia um bloco que o servidor não regista é descartada com o seu erro.

| Chave                 | Obrigatória | Valor                     | Padrão             | O que faz                                                                                                                                                                                                                                  |
| --------------------- | ----------- | ------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `infinite`            | não         | objeto                    | nenhum (vanilla)   | `fluid` tem de ser `minecraft:water`. Duas fontes ao lado de um bloco a correr criam uma terceira apenas nos locais listados; noutros, nunca. Chave omitida: regra vanilla em todo o lado. Os ficheiros de lava ignoram-na com um erro.    |
| `infinite.biomes`     | não         | lista de textos           | qualquer bioma     | IDs de bioma, ou `#` seguido de um tipo do BiomeDictionary, como `#OCEAN`.                                                                                                                                                                 |
| `infinite.dimensions` | não         | lista de textos           | qualquer dimensão  | Mesmos nomes de `byDimension`. Quando as duas listas são dadas, o local tem de corresponder às duas.                                                                                                                                       |
| `rain`                | não         | objeto                    | nenhum (desligado) | `fluid` tem de ser `minecraft:water`. Transforma a água a correr em fonte enquanto chove sobre ela, como descrito acima. Os ficheiros de lava ignoram-na com um erro, e uma chave desconhecida dentro dela descarta a entrada com um erro. |
| `rain.biomes`         | não         | lista de textos           | qualquer bioma     | Igual a `infinite.biomes`.                                                                                                                                                                                                                 |
| `rain.dimensions`     | não         | lista de textos           | qualquer dimensão  | Igual a `infinite.dimensions`.                                                                                                                                                                                                             |
| `rain.chance`         | não         | número inteiro, 1 ou mais | 160                | Uma em cada tantas colunas escolhidas se converte. Quanto menor, mais rápido; 1 converte cada coluna escolhida.                                                                                                                            |
| `rain.maxLevel`       | não         | número inteiro, de 1 a 7  | 4                  | A água a correr do nível 1 até este nível converte-se. O nível 1 fica junto a uma fonte e o 7 é a borda mais fina. A água que cai nunca se converte.                                                                                       |
| `rain.minHeight`      | não         | número inteiro            | nenhuma            | Menor Y em que o bloco de água pode estar.                                                                                                                                                                                                 |
| `rain.maxHeight`      | não         | número inteiro            | nenhuma            | Maior Y em que o bloco de água pode estar.                                                                                                                                                                                                 |
| `rain.seaLevel`       | não         | true ou false             | `false`            | `true`: só a água ao nível do mar do mundo ou abaixo é convertida. `false`: a água a qualquer altura é convertida.                                                                                                                         |
| `rain.inClaims`       | não         | true ou false             | `true`             | `true`: a água dentro de um claim é convertida como qualquer outra. `false`: a água dentro de um claim nunca é convertida.                                                                                                                 |

### Notas de versão

- **Alcance.** A 1.12.2 aceita um `spread` até 15. As versões modernas param em 7 e registam um aviso, já que o nível de fluido delas guarda apenas 8 quantidades.
- **Itens na lava.** Na 1.12.2, um item largado num fluido de material lava queima e salta com o som de queimadura. Nas versões modernas não salta.
- **Itens a afundar.** Na 1.12.2 e na 26.1.2, um item largado afunda num fluido quando nenhuma chave está definida. Na 1.20.1, 1.21.1 e 26.2 flutua devagar. `buoyancy` torna todas as versões iguais.
- **Chaves de movimento.** `drag`, `drift` e `buoyancy` são aplicados pelo mod em todas as versões, não pelo código de fluidos do jogo. `push` também, na 1.12.2, e define a corrente do fluido nas versões modernas. Um cliente com outro pacote sofre rubber-banding, como aconteceria com qualquer conteúdo que não coincide.
- **Fluidos de lava e movimento.** Na 1.12.2, um fluido de lava move as criaturas com a física da lava, ou como em terra firme quando tem uma chave de criatura ou item que substitui a sua queimadura. Nas versões modernas, as criaturas movem-se em qualquer fluido que não seja água com a física da água.
- **Vista no fluido.** Com a cabeça num fluido, um material lava enevoa a vista a cerca de um bloco e qualquer outro material a cerca de 20. A sobreposição subaquática aparece quando `drown` está ligado, ou num material água quando `drown` é omitido.

## Materiais, separadores, sons, dicionário de minérios

*blocos e itens*

`<namespace>/materials/*.json`

O caminho do ficheiro é o nome do material, que um item de ferramenta ou armadura indica depois em `material`.

```json
{
  "harvestLevel": 3,
  "durability": 1200,
  "efficiency": 9.0,
  "damage": 3.5,
  "enchantability": 18,
  "repairItem": "mypack:ruby",
  "reduction": [3, 6, 8, 3],
  "toughness": 2.0,
  "equipSound": "item.armor.equip_diamond",
  "armorTexture": "mypack:ruby"
}
```

| Chave            | Obrigatório | Valor                       | Predefinição            | O que faz                                                                                                                                                     |
| ---------------- | ----------- | --------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | não         | inteiro, 0 ou mais          | `1`                     | Nível da ferramenta. 0 madeira, 1 pedra, 2 ferro, 3 diamante; níveis superiores extraem blocos de mods, ou blocos do pacote, que exijam mais                  |
| `durability`     | não         | número inteiro              | `250`                   | Usos antes de se partir                                                                                                                                       |
| `efficiency`     | não         | número decimal              | `6.0`                   | Velocidade de mineração. O diamante é 8                                                                                                                       |
| `damage`         | não         | número decimal              | `2.0`                   | Bónus de dano de ataque                                                                                                                                       |
| `enchantability` | não         | número inteiro              | `14`                    | Qualidade dos encantamentos. O ouro é 22                                                                                                                      |
| `repairItem`     | não         | nome de item, ou `#oreName` | nenhum                  | O que o repara numa bigorna. Um valor que começa com `#` é um nome do dicionário de minérios, por isso qualquer item registado com ele repara (`#netherStar`) |
| `reduction`      | não         | lista de quatro inteiros    |                         | Pontos de armadura, pela ordem botas, calças, peitoral, capacete                                                                                              |
| `toughness`      | não         | número decimal              | `0.0`                   | Resistência da armadura, como a do diamante                                                                                                                   |
| `equipSound`     | não         | nome de som                 | `item.armor.equip_iron` | Som ao vestir a armadura                                                                                                                                      |
| `armorTexture`   | não         | prefixo de textura          | o nome do ficheiro      | A textura da armadura vestida                                                                                                                                 |
| `requires`       | não         | lista de strings            | nenhum                  | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar todos presentes, senão o ficheiro é ignorado                                          |

### Separadores criativos

*materiais, separadores, sons, dicionário de minérios*

`<namespace>/tabs/*.json`

O caminho do ficheiro é o nome do separador, a menos que `label` o substitua, e os blocos, os itens e os fluidos o nomeiam em `creativeTab`.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Chave      | Obrigatório | Valor            | Predefinição       | O que faz                                                                                                                              |
| ---------- | ----------- | ---------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | não         | texto            | o nome do ficheiro | O id do separador: os blocos e itens indicam-no em `creativeTab`, e o nome mostrado vem de `itemGroup.<label>` nos ficheiros de idioma |
| `icon`     | não         | nome de item     | nenhum             | O item mostrado no separador                                                                                                           |
| `requires` | não         | lista de strings | nenhum             | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar todos presentes, senão o ficheiro é ignorado                   |

Os separadores são lidos uma vez ao arrancar o servidor, por isso uma alteração precisa de reinício. Nem `/rdpl reload` nem `/rdplserver reload` os voltam a ler.

### Sons

*materiais, separadores, sons, dicionário de minérios*

`<namespace>/sounds/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Um ficheiro aqui regista um evento de som com o nome do ficheiro, e o seu conteúdo não é lido. O áudio vem do `assets/<namespace>/sounds.json` do próprio pacote, no formato do vanilla, por isso inclui os dois.

Os sons são lidos uma vez ao arrancar o servidor, por isso uma alteração precisa de reinício. Nem `/rdpl reload` nem `/rdplserver reload` os voltam a ler.

### Dicionário de minérios

*materiais, separadores, sons, dicionário de minérios*

`<namespace>/oredict/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Acrescenta nomes do dicionário de minérios a itens que já existem. Cada chave é um nome do dicionário de minérios e o seu valor os itens registados sob ele, por isso um ficheiro não tem chaves fixas próprias. Os blocos e itens do próprio pacote indicam os seus em `oreDict` na variante.

Uma chave que começa por `-` remove em vez de acrescentar: `"-ingotCopper": ["thermalfoundation:material:128"]` retira esse item do nome, e `["*"]` esvazia o nome. As receitas que usavam o nome deixam de corresponder ao item de imediato, que é justamente a intenção. Um nome que nada regista é recusado com um erro, e o mesmo acontece com um item que o nome não contém. Uma entrada registada para todos os metadados, como o vanilla regista `plankWood`, é removida por inteiro seja qual for o metadado indicado, e o registo avisa; indica-a com `:*` para dizer o mesmo de forma explícita.

**Cópia por padrão.** Um ficheiro com uma chave `tag` não lista nomes. Acrescenta a um só nome do dicionário de minérios cada item cujo nome de registo corresponde a um padrão, para que um pacote possa preencher um nome sem listar cada membro. As outras chaves desse ficheiro não são lidas como nomes do dicionário de minérios.

```json
{
  "tag": "logWoodAll",
  "matches": "^minecraft:log2?$",
  "from": "logWood"
}
```

| Chave      | Obrigatório | Valor                          | Predefinição | O que faz                                                                                                                                                                                                                                                                               |
| ---------- | ----------- | ------------------------------ | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`      | sim         | nome do dicionário de minérios | nenhum       | O nome que recebe os itens. Um nome com dois pontos, como `forge:ingots/copper`, é convertido no seu nome do dicionário de minérios quando existe um. Caso contrário o log diz que não há nome do dicionário de minérios nesta versão, e o ficheiro é ignorado                          |
| `matches`  | sim         | expressão regular              | nenhum       | Um padrão Java testado com uma procura contra o nome de registo de cada item, escrito `namespace:path`, por isso corresponde em qualquer parte do nome a menos que comece por `^` ou termine em `$`. Um ficheiro sem padrão, ou com uma expressão inválida, é ignorado e o log diz isso |
| `from`     | não         | nome do dicionário de minérios | nenhum       | Copia só dos itens já registados sob este nome, com os metadados que lá têm. Sem ele, todos os itens do jogo são testados e cada correspondência junta-se a `tag` para cada metadado. Um nome `from` sem membros regista um erro e não copia nada                                       |
| `requires` | não         | lista de strings               | nenhum       | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar todos presentes, senão o ficheiro é ignorado                                                                                                                                                                    |

A cópia corre uma vez, depois de cada mod ter registado os seus itens e depois de os ficheiros simples acima terem sido aplicados. Um padrão que não corresponde a nada é registado como aviso e o ficheiro não faz nada. `content.oreDictionary` na configuração desliga a pasta inteira.

```json
{
  "_note": "ruby equivalents",
  "gemRuby": ["mypack:ruby", "mypack:polished_ruby:1"],
  "oreRuby": ["mypack:ruby_ore", "minecraft:redstone_ore"]
}
```

| Chave                             | Obrigatório | Valor                   | Predefinição | O que faz                                                                     |
| --------------------------------- | ----------- | ----------------------- | ------------ | ----------------------------------------------------------------------------- |
| um nome do dicionário de minérios | sim         | lista de nomes de itens |              | Os itens registados sob ele. Metadados como terceira parte, `"mypack:ruby:1"` |
| um nome que começa por `_`        | não         | qualquer                |              | Ignorado, para que um ficheiro possa trazer uma nota para si próprio          |

O dicionário de minérios é lido uma vez ao arrancar o servidor, por isso uma alteração precisa de reinício. Nem `/rdpl reload` nem `/rdplserver reload` o voltam a ler.

## Substituições de propriedades

*blocos e itens*

`<namespace>/overrides/<target>/<name>.json`

O caminho nomeia o alvo: tudo o que vem depois de `overrides/` é o namespace e o nome do bloco, item ou tipo de poção que está a ser alterado.

Em todos os outros sítios, um pacote substitui um ficheiro ou acrescenta um. Uma substituição não faz nem uma coisa nem outra: altera as propriedades de um bloco, item ou tipo de poção que já existe, do vanilla ou de um mod, sem tocar em nenhum dos seus ficheiros. O caminho nomeia o alvo, por isso `overrides/minecraft/stone.json` altera `minecraft:stone`, e `overrides/tconstruct/<name>.json` altera o bloco desse mod da mesma forma.

Um ficheiro de substituição pode usar um seletor em vez de um caminho: `"items": [...]`, `"blocks": [...]` ou `"fluids": [...]`. Com um seletor, o caminho deixa de nomear o alvo e passa a nomear apenas o ficheiro. As chaves de item chegam então a todos os itens selecionados, as de bloco a todos os blocos selecionados e as de [fluido](#propriedades-de-fluidos) a todos os fluidos selecionados. As entradas de item e de bloco usam as formas de seletor de itens: ids, `ns:*`, `ns:id:meta`, `#ore` e `@tab:<name>`. `effects` continua a aceitar apenas caminho e é ignorada, com erro, num ficheiro com seletor. `weight` usa o id próprio de cada item, por isso também funciona com seletores.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa.

```json
{
  "requires": ["tconstruct"],
  "hardness": 0.1,
  "resistance": 3.0,
  "slipperiness": 0.98,
  "light": 10,
  "lightOpacity": 0,
  "soundType": "glass",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "flammability": 5,
  "fireSpread": 5,
  "blocksSpawns": { "radius": 48, "mobs": "hostile" },
  "blocksWeather": { "radius": 32 },
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "full3d": true,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1, "ambient": false, "showParticles": true }
    ]
  },
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

### Propriedades de blocos

*substituições de propriedades*

Todas as chaves são opcionais e um ficheiro altera apenas o que indica, por isso um ficheiro em `overrides/minecraft/stone.json` com apenas `hardness`, `light` e `soundType` faz a pedra ser minerada quase instantaneamente, brilhar e soar como vidro. Um ficheiro traz chaves de bloco, de item e de poção em conjunto. Estas aplicam-se quando o alvo é um bloco:

| Chave           | Valor                             | O que faz                                                                                                                                                                                                                                                                             |
| --------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | número decimal                    | Tempo de mineração, o mesmo valor que uma definição de bloco aceita                                                                                                                                                                                                                   |
| `resistance`    | número decimal                    | Resistência a explosões                                                                                                                                                                                                                                                               |
| `slipperiness`  | número decimal                    | `0.6` é chão normal, `0.98` é gelo                                                                                                                                                                                                                                                    |
| `light`         | `0` a `15`                        | Luz emitida                                                                                                                                                                                                                                                                           |
| `lightOpacity`  | `0` a `255`                       | Quanta luz o bloco bloqueia                                                                                                                                                                                                                                                           |
| `soundType`     | um dos tipos de som               | Sons de passo, de colocação e de quebra                                                                                                                                                                                                                                               |
| `harvestTool`   | classe de ferramenta              | O que o minera; `harvestToolLevel`, predefinição `0`, define o nível                                                                                                                                                                                                                  |
| `flammability`  | número inteiro                    | Com que facilidade arde; `fireSpread`, predefinição `5`, com que facilidade o fogo lhe chega                                                                                                                                                                                          |
| `blocksSpawns`  | objeto                            | Faz o bloco parar o spawn natural à sua volta, com os mesmos `radius`, `mobs` e `entities` que um [escudo de spawn](03-blocks-and-items-1.md#escudos-contra-spawn-e-meteorologia) de uma definição de bloco. Um escudo que a própria definição do bloco define é substituído por este |
| `blocksWeather` | objeto                            | Faz o bloco afastar a chuva e a neve à sua volta, com o mesmo `radius` que um [escudo de clima](03-blocks-and-items-1.md#escudos-contra-spawn-e-meteorologia) de uma definição de bloco. Um escudo que a própria definição do bloco define é substituído por este                     |
| `randomTick`    | objeto                            | O bloco transforma-se noutro bloco no seu tick aleatório, com os mesmos `becomes`, `chance` e `sound` que o [`randomTick`](03-blocks-and-items-1.md#chaves-de-ficheiro) de uma definição de bloco. O tick aleatório próprio do bloco, se o tiver, continua a correr primeiro          |
| `collision`     | `false` ou seis números, de 0 a 1 | Substitui a caixa contra a qual as entidades colidem, escrita como o [`collision`](03-blocks-and-items-1.md#chaves-de-ficheiro) de uma definição de bloco. `false` deixa-as passar. Funciona em blocos que criam as suas próprias caixas, como vedações, escadas e painéis            |
| `speedFactor`   | número, 0 ou mais                 | Em cada tick que uma entidade passa no bloco, a sua velocidade é multiplicada por este valor, como o [`speedFactor`](03-blocks-and-items-1.md#chaves-de-ficheiro) de uma definição de bloco                                                                                           |
| `jumpFactor`    | número, 0 ou mais                 | Multiplica o salto de um mob ou jogador que salta a partir do bloco, como o [`jumpFactor`](03-blocks-and-items-1.md#chaves-de-ficheiro) de uma definição de bloco                                                                                                                     |
| `creativeTab`   | nome de separador                 | Move o bloco para esse separador                                                                                                                                                                                                                                                      |

### Propriedades de itens

*substituições de propriedades*

E estas quando o alvo é um item:

| Chave            | Valor                                                   | O que faz                                                                                                                                                                                                                                                                                                |
| ---------------- | ------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxStackSize`   | `1` a `64`                                              | Tamanho da pilha                                                                                                                                                                                                                                                                                         |
| `maxDamage`      | número inteiro                                          | Durabilidade                                                                                                                                                                                                                                                                                             |
| `containerItem`  | nome de item                                            | Fica na grelha de criação, tal como acontece com um balde                                                                                                                                                                                                                                                |
| `food`           | objeto                                                  | Torna o item comestível, ver abaixo                                                                                                                                                                                                                                                                      |
| `weight`         | número a partir de 0                                    | Peso transportado de um item (para um bloco, do seu item), na unidade dos ficheiros de pesos. Prevalece sobre cada entrada dos ficheiros de pesos. Ver [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                    |
| `fireResistant`  | `true` ou `false`                                       | O item largado não arde no fogo nem na lava. Só substitui esta chave no item do pacote                                                                                                                                                                                                                   |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` ou uma cor do chat | Substitui a `rarity` do item do pacote, só para esta chave. Prevalece sobre a `rarity` de cada variante. Um nome desconhecido regista um erro no log e o item passa a `common`                                                                                                                           |
| `rarityWhen`     | lista de objetos                                        | Raridade pelos dados ou metadados da pilha, escrita como nos [ficheiros de item](#chaves-de-ficheiro-de-itens). Estas entradas são testadas antes das do próprio item do pacote                                                                                                                          |
| `glint`          | `true` ou `false`                                       | Força o brilho de encantamento a ligar ou a desligar                                                                                                                                                                                                                                                     |
| `full3d`         | `true` ou `false`                                       | Segurado como uma ferramenta (`true`) ou como um item simples (`false`)                                                                                                                                                                                                                                  |
| `enchantability` | int, 0 ou mais                                          | Qualidade dos encantamentos que uma mesa dá ao item, em qualquer item. O ouro é 22                                                                                                                                                                                                                       |
| `creativeTab`    | nome de separador                                       | Move o item para esse separador                                                                                                                                                                                                                                                                          |
| `harvestLevels`  | objeto de classe de ferramenta para nível               | Define o nível de colheita do item para cada classe de ferramenta que nomear, como `pickaxe`                                                                                                                                                                                                             |
| `attributes`     | objeto                                                  | Só substitui os `attributes` do item do pacote. Aceita as mesmas formas que um ficheiro de item: `{"generic.attackDamage": 4}`, ou a forma longa com `amount`, `operation` (`0` a `2`) e `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` ou `head`). Sem `slot`, usa-se a ranhura natural do item |
| `repair`         | `false`, ou um id de item, `ns:id:meta`, `#ore` ou `*`  | Só substitui o `repair` do item do pacote. `false` recusa a reparação na bigorna. `true` ou um texto vazio regista um erro e a reparação fica como estava                                                                                                                                                |

Um nome que é ao mesmo tempo bloco e item, e o item de todo o bloco colocável é, aceita os dois grupos num só ficheiro:

```json
{
  "hardness": 0.2,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1 }
    ]
  }
}
```

Em `overrides/minecraft/planks.json` isto faz com que as tábuas se partam quase tão depressa como terra e permite comê-las. `food` aceita `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` permite comer com a barra de fome cheia) e `effects`, cujas entradas são escritas exatamente como as de um tipo de poção. Um item que já é comida recebe novos `heal`, `saturation` e `alwaysEdible`; `effects` num deles não é suportado, e o registo avisa. Quando o item comestível coloca um bloco, aponta para o céu para comer, já que apontar para um bloco coloca-o: essa é a ordem de utilização do vanilla, não um bug.

### Propriedades de fluidos

*substituições de propriedades*

Um ficheiro com uma lista `fluids` altera fluidos que já existem. A lista tem nomes de fluidos, ou `*` para todos os fluidos, e estas chaves só se aplicam nesse tipo de ficheiro:

```json
{
  "fluids": ["water", "lava"],
  "temperature": 400,
  "density": 1200,
  "viscosity": 2000,
  "luminosity": 5,
  "gaseous": false,
  "color": "3366FF",
  "rarity": "uncommon",
  "unlocalizedName": "mypack.brine"
}
```

| Chave             | Valor                                  | O que faz                                                                    |
| ----------------- | -------------------------------------- | ---------------------------------------------------------------------------- |
| `temperature`     | int, kelvin                            | A temperatura do fluido                                                      |
| `density`         | int                                    | Valores negativos fazem o fluido subir                                       |
| `viscosity`       | int                                    | Quão devagar flui                                                            |
| `luminosity`      | `0` a `15`                             | Luz emitida                                                                  |
| `gaseous`         | `true` ou `false`                      | Se é tratado como gás                                                        |
| `color`           | cor hexadecimal                        | Tonalidade do fluido                                                         |
| `rarity`          | `common`, `uncommon`, `rare` ou `epic` | A raridade do fluido                                                         |
| `unlocalizedName` | texto                                  | O nome pelo qual o fluido é mostrado, lido da chave de idioma `fluid.<text>` |

### Efeitos de tipos de poção

*substituições de propriedades*

`effects` ao nível superior do ficheiro reescreve de uma só vez a lista de efeitos de um tipo de poção:

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

Em `overrides/minecraft/swiftness.json`, a Poção de Rapidez passa a conceder Levitação. Cada entrada aceita `potion` (obrigatório), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) e `showParticles` (`true`), tal como em `potion_types/`, e a lista não pode estar vazia.

### Outros mods, recarregamentos e limites

*substituições de propriedades*

Um alvo que pertence a outro mod deve levar esse mod em `requires`, para que o ficheiro seja ignorado em silêncio quando o mod não está instalado, em vez de ser comunicado como alvo em falta:

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

As substituições são em tempo real. Os valores originais são memorizados antes da primeira alteração, por isso desativar o pacote e executar `/rdpl reload` repõe tudo como estava, sem reiniciar; o mesmo acontece a cada entrada num mundo. Um ficheiro por alvo: quando dois pacotes substituem a mesma coisa, o ficheiro do pacote posterior substitui o anterior por inteiro, e o registo avisa.

Isto inclui `randomTick`: uma regra acrescentada ou retirada por um reload entra em vigor de imediato, tanto nos chunks já carregados como nos novos.

Dois limites que vale a pena conhecer. Um bloco ou item cujo próprio código calcula uma propriedade ignora o campo que está por trás, por isso a substituição aplica-se mas não muda nada; o vanilla só faz isto com a resistência a explosões das escadas, mas os mods são livres de o fazer em qualquer lado. E os itens tornados comestíveis só funcionam em itens sem comportamento próprio de clique direito: um item que já faz alguma coisa quando usado continua a fazê-lo.

As substituições exigem o pacote tanto no cliente como no servidor, já que a velocidade de mineração, a luz e o ato de comer acontecem todos no ecrã do jogador, por isso não servem para pacotes do lado do servidor. `overrides` na categoria de config `content` desativa a pasta por completo.

**O que `/rdplserver reload` recarrega.** Estas pastas são lidas de novo num mundo em execução: `anvils`, `affixes`, `enchanting`, `sleeping`, `hardness` (os grupos, não a passagem do gerador de mundo que troca blocos), `raids`, `ranks`, `fluids` (as regras de fluidos do vanilla), `orders`, `disabled` (quais os itens e blocos ocultos ou bloqueados, não as receitas já removidas), `dungeons`, `dungeonthemes`, `structuremaps`, `exposures`, `gates`, `intro`, `weights` e os saques de mobs. Um handler cuja condição só se torna verdadeira com uma alteração do pacote é registado no fim do recarregamento. Esvaziar `weights` limpa a visualização de peso em todos os clientes de uma vez.

**O que ainda precisa de reinício.** `materials`, `tabs`, `sounds`, `oredict`, o contentor e os ficheiros de blocos e itens de portway e de upgrade, `entities` (variantes de entidades), os dados dos portões de troca, as trocas de blocos de dureza na geração do mundo, as receitas que os ficheiros desativados já retiraram e o gerador já populado, tudo o que está em `worldgen`, e os ficheiros de `celestial`, `dimensions` e de estações. Alterar um destes e recarregar não faz nada até o servidor arrancar de novo.

## Grupos de dureza

*blocos e itens*

`<namespace>/hardness/*.json`

O caminho do ficheiro nomeia o grupo no registo e mais nada o lê, por isso vários ficheiros se acumulam.

Dá a um grupo de blocos um multiplicador do tempo de mineração, sorteado por posição de bloco. O bloco em si nunca é alterado: nada é registado, nada é escrito no mundo, e um mundo aberto sem o pacote é vanilla normal.

```json
{
  "blocks": ["minecraft:stone:0"],
  "except": [{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": 0,
  "maxHeight": 255,
  "unbreakable": false,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "team": "red",
  "dimensions": ["overworld"], "dimensionsAreBlacklist": false,
  "environments": ["storm"],
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### Mineração e detonação

*grupos de dureza*

| Chave             | Obrigatório | Valor                                         | Predefinição | O que faz                                                                                                                                                                                                                                                                 |
| ----------------- | ----------- | --------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | sim         | lista de nomes de blocos ou objetos           |              | O grupo. As mesmas três formas de um `replace` do worldgen                                                                                                                                                                                                                |
| `except`          | não         | lista de nomes de blocos ou objetos           | nenhum       | Retirados do grupo, diga o que disser `blocks`                                                                                                                                                                                                                            |
| `miningTime`      | não         | número, ou objeto com `min` e `max`           | `1.0`        | Quantas vezes mais tempo o bloco demora a partir, tanto para um jogador como para um mob com `digs`                                                                                                                                                                       |
| `blastResistance` | não         | número, ou objeto com `min` e `max`           | `1.0`        | Multiplica a resistência a explosões do bloco                                                                                                                                                                                                                             |
| `buckets`         | não         | 1 a 256                                       | `10`         | Em quantos degraus o intervalo é dividido                                                                                                                                                                                                                                 |
| `minHeight`       | não         | número inteiro                                | `0`          | Abaixo disto o sorteio é o degrau mais duro                                                                                                                                                                                                                               |
| `maxHeight`       | não         | número inteiro                                | `255`        | Acima disto o sorteio é o degrau mais duro                                                                                                                                                                                                                                |
| `unbreakable`     | não         | booleano                                      | `false`      | `true`: nenhum jogador em sobrevivência ou aventura e nenhum mob com `digs` consegue partir os blocos do grupo, seja qual for `miningTime`. O criativo continua a partí-los, e as explosões seguem `blastResistance`. `false`: partem-se ao ritmo que `miningTime` define |
| `field`           | não         | objeto                                        | ver abaixo   | A forma em que o sorteio se agrupa                                                                                                                                                                                                                                        |
| `requires`        | não         | lista de ids de mods ou namespaces de pacotes | nenhum       | O ficheiro é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                 |

Um único número dá a todos os blocos do grupo o mesmo multiplicador, e nada é sorteado. Um `min` e um `max` sorteiam por posição: `max` onde o campo está vazio, `min` no meio de um aglomerado, e os degraus entre eles decididos por `buckets`.

### Mineração em aventura e desbloqueios

*grupos de dureza*

| Chave         | Obrigatório | Valor            | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | ----------- | ---------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `keeps`       | não         | booleano         | `false`      | `true`: o bloco fica onde está quando a mineração o esgota: os itens largados, a experiência, o desgaste da ferramenta e o som de quebra acontecem, e o bloco continua lá para ser minerado de novo, por isso o grupo é um filão sem fim ao ritmo que `miningTime` definir. O evento de script `block_break` dispara primeiro, antes de qualquer item largado, e um script que o cancele interrompe a mineração sem nada largado. O criativo remove-o como sempre. `false`: o bloco é minerado até se esgotar, como de costume |
| `adventure`   | não         | objeto           | nenhum       | Quem pode partir o grupo no modo aventura, onde nada se parte de outra forma. `tools` lista os itens dos quais um tem de estar na mão, vazio para qualquer coisa segurada; `teams`, `players` e `entities` dizem quem, uma equipa pelo nome, um jogador pelo nome, um mob pelo id de entidade para a tarefa `digs`, e os três vazios significam qualquer um com a ferramenta. Sobrevivência e criativo não são afetados                                                                                                        |
| `advancement` | não         | `namespace:path` | nenhum       | O grupo só conta para um jogador depois de ele ter esse progresso. Dois grupos podem indicar o mesmo bloco, um com progresso e outro sem, e o desbloqueado prevalece; um jogador sem ela recebe o grupo simples, ou o vanilla se não houver. Os mobs não têm progressos, por isso um grupo restrito nunca chega a uma tarefa `digs`, e a resistência a explosões e o sorteio de textura, que não pertencem a nenhum jogador, vêm do grupo simples                                                                              |
| `becomes`     | não         | objeto           | nenhum       | Os blocos do grupo transformam-se noutro bloco, em todo o mundo, no momento em que qualquer jogador obtém `advancement`: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Todos os chunks carregados são varridos de uma vez, um chunk carregado depois é varrido ao entrar, e um chunk criado depois é varrido logo após o seu minério ser colocado, por isso o bloco antigo desaparece para sempre. Dá ao novo bloco um grupo próprio para mudar a forma como é minerado                                |

### Quem e onde

*grupos de dureza*

| Chave                                                                                                   | Obrigatório | Valor                              | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como num bloqueio de receita       | nenhum       | A posição que um jogador precisa de ter para o grupo contar para ele, verificada como num bloqueio de receita e em conjunto com `advancement` quando ambos estão definidos. Mobs não têm posição, por isso um grupo assim nunca chega a uma tarefa `digs`                                                                                 |
| `dimensions`                                                                                            | não         | lista de nomes ou ids de dimensões | qualquer     | O grupo conta apenas nestas dimensões, ou em todas exceto estas quando `dimensionsAreBlacklist` é `true`. Os mesmos nomes que o `byDimension` de um fluido, e os ids numéricos também funcionam. A velocidade de mineração, a resistência a explosões e o sorteio de textura seguem-no, e noutros locais `becomes` deixa os blocos em paz |
| `dimensionsAreBlacklist`                                                                                | não         | booleano                           | `false`      | `true`: `dimensions` nomeia as dimensões a evitar. `false`: nomeia as únicas dimensões a usar                                                                                                                                                                                                                                             |
| `environments`                                                                                          | não         | lista de nomes de ambientes        | qualquer     | O grupo conta apenas onde um destes ambientes está ativo no bloco. Quando `dimensions` também está definido, ambos têm de coincidir. A velocidade de mineração, a resistência a explosões e o sorteio de textura seguem-no                                                                                                                |

A resistência a explosões e o sorteio de textura não pertencem a jogador nenhum, por isso um grupo com posição nunca os dá.

### O campo

*grupos de dureza*

O sorteio não é feito para cada bloco totalmente por si só, ou o duro e o macio seriam pura estática, sem forma alguma. `field` decide que forma toma, e `type` escolhe entre duas maneiras de lá chegar.

```json
{
  "field": { "type": "speckle" }
}
```

| Chave  | Obrigatório | Valor                 | Predefinição | O que faz                    |
| ------ | ----------- | --------------------- | ------------ | ---------------------------- |
| `type` | não         | `speckle` ou `seeded` | `speckle`    | Qual das duas abaixo é usada |

#### speckle

*o campo*

Cada bloco sorteia o seu próprio degrau, e um bloco a uma face de distância pode passar-lhe um degrau mais fraco. Isso dá manchas densas e de grão fino, a maioria de um único bloco, com um ou outro trecho maior onde se encontram. Das duas, é a que mais se aproxima da sensação de mineração do mod de onde isto foi emprestado.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| Chave     | Obrigatório | Valor                      | Predefinição                           | O que faz                                                                                                     |
| --------- | ----------- | -------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `chances` | não         | lista de inteiros, por mil | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | Com que frequência um bloco começa em cada degrau, o mais macio por último. O que sobrar é o degrau mais duro |
| `spread`  | não         | 0.0 a 1.0                  | `0.15`                                 | Com que frequência um degrau passa para o bloco ao lado, um degrau mais fraco ou três                         |

A lista é lida com o mais macio por último, por isso a entrada final é o degrau mais macio e a primeira é um acima do mais duro. Os números acima somam 190 por mil, por isso cerca de oito blocos em cada dez não sorteiam um degrau próprio e começam no degrau mais duro. `spread` sobe depois alguns deles, o que deixa pouco mais de sete em cada dez no degrau mais duro, e os restantes ficam espalhados pelos mais macios.

#### seeded

*o campo*

As sementes ficam numa malha calculada a partir do mundo e da posição, e o degrau de um bloco vem da proximidade da semente mais próxima. Isso dá trechos menos numerosos, maiores e mais arredondados que se fundem uns nos outros, e pode fazer crescer braços.

```json
{
  "field": {
    "type": "seeded",
    "cell": 8,
    "seeds": 1,
    "reach": 3.0,
    "arms": 0,
    "armReach": 0.0
  }
}
```

| Chave      | Obrigatório | Valor                  | Predefinição | O que faz                                  |
| ---------- | ----------- | ---------------------- | ------------ | ------------------------------------------ |
| `cell`     | não         | número inteiro, blocos | `8`          | A distância entre as sementes              |
| `seeds`    | não         | 1 a 4                  | `1`          | Sementes em cada célula                    |
| `reach`    | não         | número decimal, blocos | `3.0`        | Até onde chega a influência de uma semente |
| `arms`     | não         | 0 a 6                  | `0`          | Braços que irradiam de cada semente        |
| `armReach` | não         | número decimal, blocos | `0.0`        | Até onde chegam os braços                  |

Com `arms` omitido, os trechos são redondos. Dar braços a uma semente transforma-a num nó com tentáculos, e os braços de nós vizinhos estendem-se uns para os outros, o que é um filão e não uma bolha. Mantém `reach` acima de metade de `cell`, ou os trechos não conseguem tocar-se e obténs bolas separadas sem nada entre elas.

### Mostrar

*grupos de dureza*

O multiplicador é invisível por si só. Para deixar um jogador ver quais os blocos resistentes, dá ao bloco um blockstate com uma variante por bucket, todas de peso igual, listadas com a mais dura primeiro:

```json
{
  "variants": {
    "normal": [
      { "model": "mypack:stone_step0", "weight": 1 },
      { "model": "mypack:stone_step1", "weight": 1 }
    ]
  }
}
```

O Minecraft já escolhe uma variante a partir da posição de um bloco, e um grupo de dureza entrega-lhe o bucket em vez disso, por isso a textura e o multiplicador concordam sempre.

Três coisas têm de estar certas, e nenhuma delas se anuncia quando está errada.

**Exatamente `buckets` entradas, todas com o mesmo peso.** O bucket é usado como uma posição na lista, por isso uma lista de tamanho diferente, ou uma em que os pesos diferem, aponta silenciosamente para a textura errada.

**Um nome de modelo sem `block/` à frente.** Um blockstate acrescenta `block/` sozinho, por isso `"model": "mypack:step_stone"` lê o ficheiro em `models/block/step_stone.json`. Escrever `mypack:block/step_stone` procura `models/block/block/step_stone.json`, que não existe, e a entrada é descartada sem uma palavra.

**A mesma chave que o jogo pede.** Nem todos os blocos são indexados como as suas propriedades sugerem. A pedra do vanilla indexa tudo sob `normal`, não `variant=stone`, por isso uma substituição que só escreve `variant=stone` é fundida e depois nunca consultada. Escrever as duas chaves é seguro, já que a fusão é feita por chave e um pacote prevalece sobre o que veio antes.

Define `worldgenDebug` como `true` e todos os grupos de dureza são verificados contra o seu modelo processado ao entrar num mundo, indicando o blockstate, quantas variantes sobreviveram, que textura cada uma acabou por receber e quais os pacotes que o jogo fundiu para chegar lá. É a forma mais rápida de encontrar qualquer um dos três problemas acima, e também avisa quando a substituição de um blockstate partilhado alterou um estado que o grupo nunca indicou.

### O que não alcança

*grupos de dureza*

Apenas a mineração do próprio jogador é alterada. As máquinas que partem blocos leem a dureza do bloco diretamente e não são afetadas. Os blocos que um jogador coloca são sorteados como quaisquer outros, já que o sorteio pertence ao lugar e não ao bloco, e um bloco levado para outro lugar assume o que o seu novo lugar disser.

## Sementes de erva

*blocos e itens*

`<namespace>/grass_seeds/*.json`

O caminho do ficheiro dá-lhe nome no log e mais nada o lê, por isso vários ficheiros se acumulam.

Altera as sementes que podem cair ao partir erva alta. Um pacote acrescenta a sua própria semente à lista ou retira uma do vanilla.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Chave          | Tipo                 | Predefinição | O que faz                                                                                                                                                       |
| -------------- | -------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | lista                | nenhuma      | Sementes a acrescentar. Cada entrada é um objeto com as chaves abaixo.                                                                                          |
| `add[].item`   | id de item           | nenhuma      | A semente, como `namespace:name` ou `namespace:name:meta`. Um item desconhecido regista uma linha no log com o nome do ficheiro e o id, e a entrada é ignorada. |
| `add[].weight` | número               | `10`         | Peso da semente face às outras da lista: quanto maior, mais vezes cai. As sementes de trigo do vanilla pesam 10. O mínimo é 1.                                  |
| `remove`       | lista de ids de item | nenhuma      | Sementes a retirar da lista, incluindo as do vanilla. Um `remove` que não corresponde a nenhuma entrada regista que não encontrou nada.                         |
| `requires`     | lista                | nenhuma      | Ids de pacotes que têm de estar todos carregados para o ficheiro se aplicar.                                                                                    |

Primeiro correm as remoções de todos os ficheiros e só depois as adições, por isso uma semente retirada num ficheiro e acrescentada noutro fica presente. A lista é reposta à do jogo antes de cada reload, por isso retirar um pacote restaura as sementes de trigo.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](03-blocks-and-items-1.md) · [Seguinte →](04-crafting-loot-and-trade.md)
