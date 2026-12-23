[Índice](../../HOWTO.md#português-brasil) · [← Anterior](03-blocks-and-items-1.md) · [Próximo →](04-crafting-loot-and-trade.md)

## Itens

*blocos e itens*

`<namespace>/items/*.json`

O caminho do arquivo é o nome de registro do item, então `mypack/items/ruby.json` registra `mypack:ruby`. As chaves dentro de `variants` nomeiam os valores de metadados desse item, e o modelo de cada uma fica em `models/item/ruby/<chave>.json`.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as de que precisa. Uma chave marcada para um tipo é lida apenas por esse tipo.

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

| Tipo                | O que você obtém                                                                                                                                              |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`             | Um item simples. Usado quando `type` está ausente                                                                                                             |
| `food`              | Comido, com fome e saturação                                                                                                                                  |
| `drink`             | Bebido em vez de comido, devolvendo um recipiente vazio                                                                                                       |
| `tool`              | Picareta, machado, pá ou espada a partir de um material                                                                                                       |
| `armor`             | Capacete, peitoral, calças ou botas a partir de um material                                                                                                   |
| `seed`              | Planta uma das suas plantações                                                                                                                                |
| `potion`            | Aplica os efeitos de poção que você definiu quando usado                                                                                                      |
| `portway`           | Viaja até uma rota: abre o menu de todas as paradas ou vai até aquela a que está ligado. Veja [Rotas](03-blocks-and-items-1.md#rotas)                         |
| `potion_bottle`     | Guarda os seus tipos de poção e os mostra em uma aba criativa                                                                                                 |
| `container_upgrade` | Transforma um contêiner colocado em um maior, mantendo o que há dentro dele. Veja [Melhorando um contêiner](03-blocks-and-items-1.md#melhorando-um-contêiner) |
| `rocket`            | Coloca uma das suas variantes de foguete do Galacticraft em uma plataforma de lançamento                                                                      |
| `record`            | Um disco de música que toca numa jukebox. As suas chaves `jukebox` estão descritas abaixo                                                                     |
| `bow`               | Um arco com durabilidade, item de reparo, dano de flecha, velocidade de flecha, tempo de puxada e dispersão próprios. Suas chaves estão escritas abaixo       |

Um `potion_bottle` lista o que pode guardar com `potionTypes`, uma lista de nomes de tipos de poção como `["mypack:ruby_tonic"]`. Um com a lista vazia não registra nada, e o log avisa.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Chave       | Significado                                                                                                                                        |
| ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | Um nome de item, como outro `potion_bottle` ou `minecraft:splash_potion`. Pólvora no suporte de poções transforma este frasco nele. Padrão: nenhum |
| `lingering` | Um nome de item em que o sopro de dragão transforma a forma `splash`, então precisa de `splash`. Padrão: nenhum                                    |

Um `rocket` cita a variante de entidade que coloca com `rocket`. Ele precisa do Galacticraft e, sem ele ou sem `rocket`, não registra nada, e o log avisa. Veja os foguetes do Galacticraft em Variantes de entidades.

Um `record` é um disco de música. O seu objeto `jukebox` dá nome à música e define como ela se comporta numa jukebox.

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

| Chave                | Obrigatória | Valor          | Padrão                         | O que faz                                                                                                                                                                                            |
| -------------------- | ----------- | -------------- | ------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jukebox.sound`      | sim         | id de som      | nenhum                         | A música que a jukebox toca. Sem ela um erro é registrado no log e o item não é registrado                                                                                                           |
| `jukebox.ticks`      | não         | int, 1 ou mais | a música nunca termina sozinha | A duração da música em ticks. A 1.12.2 ignora, já que uma jukebox da 1.12.2 nunca encerra uma música                                                                                                 |
| `jukebox.comparator` | não         | 0 a 15         | veja abaixo                    | O nível que um comparador lê de uma jukebox com o disco. Omitido, a 1.12.2 mantém o nível do vanilla, e a 1.20.1 em diante dão 1. Um valor fora de 0 a 15 é registrado no log e tratado como omitido |

Um `bow` é um arco seu. Todas as chaves são opcionais, e um arco sem nenhuma delas é o arco do vanilla.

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

| Chave        | Obrigatório | Valor                                   | Padrão          | O que faz                                                                                                                                                         |
| ------------ | ----------- | --------------------------------------- | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | não         | int, 0 ou mais                          | `384`           | Disparos até quebrar. `0` nunca desgasta                                                                                                                          |
| `repair`     | não         | id de item, ou `#` e um nome de minério | nenhum          | O que o repara na bigorna. Um nome de minério como `#gemRuby` aceita qualquer item com esse nome no dicionário de minérios                                        |
| `damage`     | não         | float, 0 ou mais                        | `1.0`           | Multiplica o dano base da flecha. Poder soma por cima, como no vanilla                                                                                            |
| `velocity`   | não         | float, 0 ou mais                        | `1.0`           | Multiplica a velocidade da flecha. Uma flecha mais rápida também acerta mais forte, como no vanilla                                                               |
| `drawTime`   | não         | float, 0.05 ou mais                     | `1.0`           | Escala os 20 ticks de uma puxada completa. `0.5` puxa em 10 ticks. A animação de puxada acompanha isso, então os valores `pull` do modelo continuam indo de 0 a 1 |
| `inaccuracy` | não         | float, 0 ou mais                        | `1.0`           | Quanto as flechas se desviam. `0` voa reto                                                                                                                        |
| `ammo`       | não         | lista de ids de item                    | qualquer flecha | Só estes itens carregam o arco. Um que não seja item de flecha dispara uma flecha comum, e é recolhido como flecha comum                                          |

As chaves de arco em um item de outro tipo são registradas no log e ignoradas. O modelo é seu: dê a ele os overrides `pull` e `pulling` de costume, como faz o modelo do arco vanilla.

Um item simples com `locates` é uma bússola localizadora. O clique direito procura o lugar mais próximo com esse nome e aponta o item para ele, e quem o segura é informado de onde a agulha parou. O nome é uma estrutura vanilla como `Village`, o id de um bioma como `minecraft:river` ou um nome registrado com `locateAs`. O item empilha até 1, e `cooldown` define por quanto tempo ele recusa outra busca.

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

O destino fica guardado na pilha, então o item continua apontando para ele até o próximo clique direito e gira em qualquer outra dimensão. A agulha é desenhada pelo modelo do próprio item, que usa a mesma substituição `angle` da bússola vanilla, uma entrada por quadro:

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

Um item simples com `sleepingBag` é um saco de dormir. Com um clique direito na face de cima de um bloco sólido, à noite, quem o segura se deita no bloco acima. Valem as mesmas condições de uma cama: noite, uma dimensão que permita dormir e nenhuma criatura hostil a até oito blocos. A noite é pulada quando todos os jogadores dormem, como com as camas. Acordar não muda o ponto de renascimento, e o saco continua no inventário. `cooldown` impede que ele seja usado de novo logo em seguida.

### Chaves de arquivo de itens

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

Um nome de `locates` que começa com `#` é uma tag, e esta versão não tem tags de estrutura: o item é registrado sem `locates` e o log avisa.

| Chave                 | Obrigatória       | Valor                                                        | Padrão                          | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| --------------------- | ----------------- | ------------------------------------------------------------ | ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `variants`            | sim               | objeto de nome de variante para variante                     |                                 | Uma entrada por valor de metadados. A chave dá nome a esse valor no blockstate, no caminho do modelo e na chave de idioma. O nome de registro vem do próprio caminho do arquivo                                                                                                                                                                                                                                                                                                                                                                                    |
| `type`                | não               | um dos tipos acima                                           | `basic`                         | Qual tipo o item assume                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `creativeTab`         | não               | nome da aba                                                  | nenhum                          | A aba em que aparece                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `material`            | tool, armor       | nome do material                                             | nenhum                          | De qual dos seus materiais é feito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `toolClass`           | ferramenta        | `pickaxe`, `axe`, `shovel`, `sword`, `hoe`                   | nenhum                          | Qual ferramenta é. Uma `hoe` é uma enxada vanilla feita do material: ela prepara o solo como a enxada do jogo faz, e `attackSpeed` não se aplica a ela                                                                                                                                                                                                                                                                                                                                                                                                             |
| `durability`          | arco              | int, 0 ou mais                                               | `384`                           | Disparos até o arco quebrar. Veja [Tipos de ítem](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `repair`              | arco              | id de item ou nome de minério com `#`                        | nenhum                          | O que repara um arco. Veja [Tipos de ítem](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `damage`              | arco              | float                                                        | `1.0`                           | Multiplica o dano da flecha. Veja [Tipos de ítem](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `velocity`            | arco              | float                                                        | `1.0`                           | Multiplica a velocidade da flecha. Veja [Tipos de ítem](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `drawTime`            | arco              | float                                                        | `1.0`                           | Escala o tempo de puxada completa. Veja [Tipos de ítem](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `inaccuracy`          | arco              | float                                                        | `1.0`                           | Quanto as flechas se desviam. Veja [Tipos de ítem](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `ammo`                | arco              | lista de ids de item                                         | qualquer flecha                 | O que carrega o arco. Veja [Tipos de ítem](#tipos-de-itens)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `slot`                | armor             | `head`, `chest`, `legs`, `feet`                              | nenhum                          | Onde é vestido. `helmet`, `chestplate`, `leggings` e `boots` também funcionam                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `eat`                 | food              | booleano                                                     | `false`                         | `true`: usa a animação de comer. `false`: sem animação de comer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `alwaysEdible`        | food              | booleano                                                     | `false`                         | `true`: pode ser comido com a barra de fome cheia. `false`: só com fome, como no vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `useDuration`         | drink, potion     | int, ticks                                                   | `32`                            | Para `drink` e `potion`: quanto tempo leva para beber, em ticks (20 ticks = 1 segundo). Os outros tipos ignoram                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `attackReach`         | não               | float, blocos                                                | `3.0`                           | Até onde chega um golpe com o item na mão principal. Vale também para o clique direito em criaturas. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `sweep`               | não               | objeto                                                       | nenhum                          | Fere também outras criaturas ao redor de um golpe com força total. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `combo`               | não               | objeto                                                       | nenhum                          | Golpes dados com no máximo `window` ticks entre si percorrem `steps`. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `fireSeconds`         | não               | int, 0 ou mais                                               | `0`                             | Um golpe que acerta põe o alvo em chamas por este número de segundos. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `fireSkips`           | não               | lista de ids ou tipos de entidade                            | nenhum                          | Mobs que um golpe que acerta nunca põe em chamas, como os que `finisher` já trata. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `finisher`            | não               | objeto                                                       | nenhum                          | Um golpe de acabamento contra os mobs listados, dado depois do golpe no fim do tick. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `chargeLeap`          | não               | objeto                                                       | nenhum                          | Segure o uso e solte para lançar o jogador. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `landingSlam`         | não               | objeto                                                       | nenhum                          | Cair depois de tempo suficiente no ar machuca e afeta tudo por perto. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `fallImmune`          | não               | booleano                                                     | `false`                         | Só armadura. `true` numa peça `feet`: quem a veste não leva dano de queda. Outro slot ou outro tipo registra um erro no log e a chave é ignorada                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `explosionResistance` | não               | float, 0 a 1                                                 | `0`                             | Só armadura. A parcela do dano de explosão descontada; `0.1` é dez por cento. Somada entre as peças vestidas e limitada a `1`. Ela sai antes de os pontos de armadura contarem                                                                                                                                                                                                                                                                                                                                                                                     |
| `knockbackResistance` | não               | float, 0 a 1                                                 | `0`                             | Só armadura. Resistência a recuo somada enquanto a peça está vestida no próprio slot dela; `0.6` é sessenta por cento, e `1` é nenhum recuo. Soma-se à resistência a recuo genérica de quem veste e desaparece quando a peça sai                                                                                                                                                                                                                                                                                                                                   |
| `attractItems`        | não               | objeto                                                       | nenhum                          | Puxa os itens largados em direção a quem o segura a cada tick: na armadura enquanto é vestida, em qualquer outro item enquanto está na mão principal. Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                                  |
| `heldSound`           | não               | nome de som                                                  | nenhum                          | Um som em loop para o jogador que segura o item em qualquer das mãos, como o zumbido de um sabre de luz, e que para assim que o item é trocado ou guardado. Só quem segura ouve, em volume máximo e sem direção. O som não precisa de entrada em `sounds.json` além da que nomeia o arquivo                                                                                                                                                                                                                                                                        |
| `onHit`               | não               | lista de objetos                                             | nenhum                          | Cada entrada aplica um efeito de poção e/ou dano em área quando um golpe acerta. Veja [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `unbreakable`         | não               | `true` ou `false`                                            | `false`                         | O item não sofre desgaste e não mostra barra de dano                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `noBlockBreak`        | não               | `true` ou `false`                                            | `false`                         | Um golpe com o item na mão principal não quebra bloco algum, como faz uma espada criativa                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `attackSpeed`         | não               | float                                                        | conforme a classe da ferramenta | Para `tool`, o atributo de velocidade de ataque, como em uma espada, que é `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `cooldown`            | não               | int, ticks                                                   | `0`                             | Para `food`, `drink` e `potion`, por quanto tempo o item recusa novo uso depois de consumido, e `runs` e `script` são executados assim que ele é consumido; num item com `rolls`, o tempo entre rolagens; num item com `runs`, o tempo até o próximo clique direito, mostrado como a varredura de recarga do item vanilla                                                                                                                                                                                                                                          |
| `container`           | food, drink       | nome de item                                                 | nenhum                          | O que sobra, como uma garrafa ou uma tigela, devolvido quando o último item de uma pilha é consumido                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `crop`                | seed              | nome de bloco                                                | nenhum                          | A plantação que planta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `soil`                | seed              | nome de bloco                                                | `minecraft:farmland`            | Onde pode ser plantada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `portway`             | portway           | objeto                                                       | nenhum                          | As configurações de um item de viagem: as [chaves de rota](03-blocks-and-items-1.md#rotas) que valem para uma viagem, mais `consume` e `bind`. Veja [Itens de viagem](03-blocks-and-items-1.md#itens-de-viagem)                                                                                                                                                                                                                                                                                                                                                    |
| `upgrade`             | container_upgrade | objeto                                                       | nenhum                          | As configurações de um item de melhoria de contêiner: `paths`, `consume` e `unopenedLoot`. Veja [Melhorando um contêiner](03-blocks-and-items-1.md#melhorando-um-contêiner)                                                                                                                                                                                                                                                                                                                                                                                        |
| `rocket`              | rocket            | `namespace:nome`                                             | nenhum                          | A variante de entidade que coloca                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `rolls`               | não               | `coin`, `d6`, `2d6+1`, um dado ou um baralho                 | nenhum                          | Num item simples, um clique direito rola como `/rdplserver game` faria e conta ao público padrão do pacote. Veja [Dados e baralhos](08-game-modes.md#dados-e-baralhos)                                                                                                                                                                                                                                                                                                                                                                                             |
| `rollStore`           | não               | nome de um objetivo                                          | nenhum                          | Para um item com `rolls`, o objetivo do placar que recebe o total da rolagem como pontuação de quem o segura a cada uso. Um objetivo que não existe faz a rolagem ser recusada com uma linha no chat                                                                                                                                                                                                                                                                                                                                                               |
| `bauble`              | não               | `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` | nenhum                          | O espaço do Baubles em que o item pode ser equipado, para qualquer tipo de item. Ignorado se o Baubles não estiver instalado                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `wornEffects`         | não               | lista de efeitos                                             | nenhum                          | Efeitos de poção mantidos em quem usa o item enquanto ele estiver no seu espaço do Baubles, como `potion`, `amplifier`, `ambient` e `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                                |
| `wornAttributes`      | não               | lista de alterações de atributos                             | nenhum                          | Alterações de atributos mantidas em quem usa o item enquanto ele estiver no seu espaço do Baubles, como `attribute`, `amount` e `operation`                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `locates`             | não               | `Village`, `minecraft:river`                                 | nenhum                          | Em um item simples, o clique direito procura o lugar mais próximo com esse nome e aponta o item para ele, como uma bússola. O nome é uma estrutura ou um bioma vanilla, ou um nome registrado com `locateAs`. O item empilha até 1. Veja o parágrafo da bússola localizadora acima                                                                                                                                                                                                                                                                                 |
| `locatesEye`          | não               | booleano                                                     | `false`                         | `true`: para um item que `locates`, um clique direito que encontra o lugar também lança um olho de Ender do portador em direção a ele, voando como um olho de Ender comum                                                                                                                                                                                                                                                                                                                                                                                          |
| `locatesSound`        | não               | identificador de som                                         | nenhum                          | Para um item que `locates`, um som tocado ao portador a cada clique direito, como `minecraft:entity.endereye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `locatesRange`        | não               | inteiro, em blocos                                           | `0`                             | Para um item que `locates`, a que distância o lugar pode estar, medida na horizontal a partir do portador. Um lugar mais distante conta como não encontrado. `0` não define limite                                                                                                                                                                                                                                                                                                                                                                                 |
| `passesTurn`          | não               | booleano                                                     | `false`                         | `true`: num item simples, um clique direito passa a vez de quem o segura, como `/rdplserver game pass` faz. `false`: não passa. Veja [Turnos](08-game-modes.md#turnos)                                                                                                                                                                                                                                                                                                                                                                                             |
| `sleepingBag`         | não               | booleano                                                     | `false`                         | `true`: num item simples, um clique direito sobre um bloco deita quem o segura para dormir, pulando a noite como uma cama faz. Nunca define o ponto de renascimento e não é gasto. Vale só onde dormir é permitido. Ignorado com `locates`, `rolls` ou `passesTurn`. `false`: um clique direito não deita quem o segura                                                                                                                                                                                                                                            |
| `firework`            | não               | objeto                                                       | nenhum                          | Um clique direito lança ou explode um fogo de artifício, para qualquer tipo de item. Veja [Fogos de artifício](#fogos-de-artifício)                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `runs`                | não               | id de função                                                 | nenhum                          | Um clique direito, no ar ou sobre um bloco, executa a função como e no lugar do portador, no servidor. Funciona em itens simples, e roda depois do uso fixo de `rolls`, `locates`, `passesTurn` ou `sleepingBag` quando o item tem um; ferramenta, armadura e itens de contêiner mantêm o próprio clique direito. Um item de comida, bebida ou poção a executa quando o item é consumido, e um script que retorna `"cancel"` pula a recarga. Uma função que nenhum pacote fornece é registrada no log e nada roda. Sem ela, o clique direito faz o que fazia antes |
| `script`              | não               | texto                                                        | nenhum                          | Um script a rodar no clique direito, veja [Scripts](09-control-1.md#scripts). Pode ser definido junto com `runs`. Um script cujo resultado é `"cancel"` pula a recarga do item                                                                                                                                                                                                                                                                                                                                                                                     |
| `needs`               | não               | objeto                                                       | nenhum                          | O que o jogador precisa atender para usar o item. Quem não atende não pode dar clique direito nem bater com o item, e é avisado de que ainda não pode usá-lo. As chaves são `advancement` e as chaves de condição do `unlock` de um portão: `team`, `notTeam`, `anyTeam`, `tag`, `objective` com `scoreAtLeast`, e `scoreOf`. Veja o exemplo acima                                                                                                                                                                                                                 |
| `scriptFile`          | não               | caminho                                                      | nenhum                          | O mesmo, como um caminho sob `scripts/` terminando em `.js`, veja [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `requires`            | não               | lista de ids de mods ou namespaces de pacotes                | nenhum                          | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `weight`              | não               | número a partir de 0                                         | nenhum                          | Peso carregado de um item (para um bloco, do seu item), na unidade dos arquivos de pesos. Prevalece sobre cada entrada dos arquivos de pesos. Veja [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                                                                                                                                                                                                                                                  |
| `fireResistant`       | não               | booleano                                                     | `false`                         | `true`: o item largado não queima no fogo nem na lava                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `rarity`              | não               | `common`, `uncommon`, `rare`, `epic` ou uma cor do chat      | `common`                        | Define a raridade do item, que colore o nome dele. Uma cor como `gold` ou `dark_purple` também funciona. Prevalece sobre a `rarity` de cada variante. Um nome desconhecido registra um erro no log e o item fica `common`                                                                                                                                                                                                                                                                                                                                          |
| `rarityWhen`          | não               | lista de objetos                                             | nenhum                          | Uma raridade que depende da pilha. Cada entrada tem uma `rarity`, escrita como acima, e `nbt` (SNBT que os dados da pilha devem conter), `damage` (os metadados da pilha), ou ambos. A primeira entrada que casar vence, sobre `rarity`                                                                                                                                                                                                                                                                                                                            |
| `glint`               | não               | booleano                                                     | inalterado                      | `true`: o item sempre mostra o brilho de encantamento. `false`: nunca mostra, mesmo encantado                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `enchantability`      | não               | int, 0 ou mais                                               | inalterado                      | Quão bons são os encantamentos que uma mesa dá ao item, em qualquer tipo de item. Ouro é 22                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `full3d`              | não               | booleano                                                     | inalterado                      | `true`: segurado como uma ferramenta ou espada. `false`: segurado como um item comum                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `attributes`          | não               | objeto                                                       | nenhum                          | Modificadores de atributo somados aos do próprio item, como `{"generic.attackDamage": 4}`. A forma longa, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, também define a `operation` (`0` a `2`) e o `slot`: `mainhand`, `offhand`, `feet`, `legs`, `chest` ou `head`. Sem slot, usa-se o slot natural do item: o slot de armadura para armadura, offhand para escudo, mainhand nos demais. Os modificadores somam-se aos do próprio item, então uma espada de ferro com `+4` de dano mostra `1 + 5 + 4 = 10`                              |
| `repair`              | não               | `false`, ou um id de item, `ns:id:meta`, `#ore` ou `*`       | nenhum                          | `false` recusa o reparo na bigorna, embora dois itens iguais ainda se combinem. Uma string é o que repara o item, ao custo vanilla. `true` ou uma string vazia registra um erro no log e deixa o reparo como está. O `repair` do próprio item prevalece sobre qualquer arquivo de regras de bigorna e funciona com as bigornas desligadas. Em um `bow`, uma string continua sendo o material de reparo do próprio arco, como antes                                                                                                                                 |

`attractItems` aceita `radius`, em blocos (`4.0`, de 0.5 a 32), e `strength`, com que força cada tick empurra um item em sua direção, em blocos por tick ao quadrado (`0.004`, de 0.0001 a 0.2; a gravidade é 0.04). Itens que ainda não podem ser pegos são deixados em paz. Duas peças com `attractItems` puxam cada uma, então somam. Uma chave com valor fora da faixa registra um erro no log e usa o padrão.

### Fogos de artifício

*itens*

Um objeto `firework` em qualquer item, seja qual for o seu `type`, faz o clique direito lançar um foguete. O foguete é um foguete vanilla, então o voo, a explosão vanilla e o dano funcionam como de costume, e as explosões de partículas do próprio item vêm por cima.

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

| Chave        | Obrigatória | Valor                      | Padrão   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------ | ----------- | -------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | não         | objeto                     | nenhum   | Um clique direito com o item lança ou explode um fogo de artifício                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `replaceUse` | não         | booleano                   | `false`  | `false`: um item que já tem um clique direito próprio (comida, bebida, ferramenta, `rolls`, `locates` e assim por diante) o mantém, e o fogo de artifício só dispara agachado. Um item sem uso próprio dispara com um clique simples. `true`: um clique simples sempre dispara e o uso próprio do item se perde                                                                                                                                                                                                                       |
| `mode`       | não         | `launch` ou `burst`        | `launch` | `launch`: um foguete sobe durante `flight` e explode. `burst`: o foguete explode de imediato no alvo                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `on`         | não         | `block`, `air` ou `both`   | `block`  | `block`: clique direito em um bloco, e o foguete fica de pé na face clicada como um vanilla. `air`: clique direito no ar, e ele parte 2 blocos adiante na direção do olhar. `both`: qualquer um dos dois                                                                                                                                                                                                                                                                                                                              |
| `flight`     | não         | inteiro de `0` a `3`       | `1`      | Tempo de voo como no vanilla, em que `1` é cerca de um segundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `consume`    | não         | booleano                   | `true`   | `true`: um item é gasto a cada lançamento. No Criativo nunca se gasta nenhum. `false`: nenhum item é gasto                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `dispense`   | não         | booleano                   | `true`   | `true`: um dispensador dispara o item como um foguete: `launch` pelo lado para o qual aponta, `burst` no bloco à frente. `false`: o dispensador solta o item como faz sem `firework`                                                                                                                                                                                                                                                                                                                                                  |
| `explosions` | não         | lista                      | nenhum   | As explosões vanilla, cada uma com as chaves abaixo. Uma lista vazia significa nenhuma explosão vanilla e nenhum dano vanilla                                                                                                                                                                                                                                                                                                                                                                                                         |
| `detonate`   | não         | id de função ou objeto     | nenhum   | Uma função executada na posição do foguete toda vez que ele explode, no servidor. O evento de script `firework_burst` dispara no mesmo momento. Uma função que nenhum pacote fornece é registrada no log e nada roda. A forma de objeto aceita `runs`, `script` ou `scriptFile`, `args` e `include`, todos opcionais, como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). A função roda primeiro, depois o script, com `pos` vinculado. Um script que falha é registrado no log e não altera nada |
| `burst`      | não         | objeto ou lista de objetos | nenhum   | As explosões do próprio item: partículas do item lançadas da posição do foguete quando ele detona. Um único objeto conta como uma lista de um                                                                                                                                                                                                                                                                                                                                                                                         |

**Chaves de uma entrada de `explosions`**

| Chave              | Obrigatória | Valor                                                    | Padrão                         | O que faz                                                                 |
| ------------------ | ----------- | -------------------------------------------------------- | ------------------------------ | ------------------------------------------------------------------------- |
| `shape`            | não         | `small_ball`, `large_ball`, `star`, `creeper` ou `burst` | `small_ball`                   | A forma vanilla dessa explosão                                            |
| `colors`, `fade`   | não         | lista de cores hexadecimais                              | `colors` branco, `fade` nenhum | As cores e as cores para as quais elas esmaecem, como os corantes vanilla |
| `trail`, `twinkle` | não         | booleano                                                 | `false`                        | `true`: o rastro e a cintilação do vanilla. `false`: nem um nem outro     |

**Chaves de uma entrada de `burst`**

| Chave      | Obrigatória           | Valor                                    | Padrão                                                  | O que faz                                                                                                                                                                                                                                                                        |
| ---------- | --------------------- | ---------------------------------------- | ------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | sem `texture`         | nome de item                             | nenhum                                                  | O item cujo ícone as partículas mostram. Obrigatório, a menos que `texture` esteja definido; do contrário, a entrada é deixada de fora com um erro no log                                                                                                                        |
| `texture`  | não                   | caminho de textura                       | nenhum                                                  | Uma partícula desenhada a partir de uma textura em vez de um item: `mypack:particle/popcorn` é `assets/mypack/textures/particle/popcorn.png`. Precisa do RDPL no cliente; um cliente sem ele não vê partícula desta entrada. Com `particle` e `texture` juntos, usa-se `texture` |
| `count`    | não                   | inteiro de `1` a `200`                   | `40`                                                    | Quantas partículas                                                                                                                                                                                                                                                               |
| `speed`    | não                   | decimal                                  | `0.3`                                                   | Velocidade das partículas, em blocos por tick                                                                                                                                                                                                                                    |
| `pattern`  | não                   | `sphere`, `ring`, `fountain` ou `points` | `sphere`                                                | `sphere`: em todas as direções. `ring`: um círculo horizontal plano. `fountain`: um cone para cima. `points`: a lista `points`                                                                                                                                                   |
| `points`   | com `pattern: points` | lista de `[x, y, z]`                     | nenhum                                                  | Uma partícula por ponto, lançada naquela direção escalada para `speed`. `count` é ignorado. Sem um ponto utilizável a entrada é descartada                                                                                                                                       |
| `spread`   | não                   | decimal de `0` a `1`                     | `0`                                                     | Variação aleatória somada a cada direção                                                                                                                                                                                                                                         |
| `delay`    | não                   | inteiro de `0` a `40`                    | `0`                                                     | Ticks após a detonação em que esta entrada dispara, a partir de onde o foguete explodiu                                                                                                                                                                                          |
| `sound`    | não                   | nome de som                              | a explosão quando `explosions` está vazia, senão nenhum | Um som que o servidor toca na detonação. A explosão vanilla toca o seu próprio                                                                                                                                                                                                   |

**Qualquer forma é um dado.** Um padrão `points` usa as direções que você escrever, então um coração, uma letra ou um anel de grãos dispensa código. Dê a ele quantas entradas a forma pedir, e use `delay` para desenhar uma depois da outra.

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

**Fabricação de fogos de artifício**

Um pacote pode criar um foguete e uma estrela como receitas próprias. As receitas são dinâmicas, então nenhuma aparece no livro de receitas nem no JEI. Um foguete criado é lançado com o voo e as explosões vanilla vindas da grade, não com `flight` e `explosions` do objeto `firework` do item, e suas próprias entradas de `burst` continuam vindo desse objeto. Um foguete criado sem estrela não tem explosões vanilla, e `explosions` não são adicionadas, como no vanilla.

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

| Chave       | Obrigatório | Valor                                    | Padrão                              | O que faz                                                                                                                                        |
| ----------- | ----------- | ---------------------------------------- | ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`      | sim         | `resourcedatapackloader:firework_rocket` | nenhum                              | O tipo da receita                                                                                                                                |
| `result`    | não         | objeto de item com `item` e `count`      | `minecraft:fireworks`, contagem `3` | O foguete criado                                                                                                                                 |
| `paper`     | não         | objeto de item                           | `minecraft:paper`                   | O único papel que a grade aceita                                                                                                                 |
| `powder`    | não         | objeto de item                           | `minecraft:gunpowder`               | O voo: a quantidade de pólvora na grade, de `1` a `maxPowder`                                                                                    |
| `star`      | não         | objeto de item                           | `minecraft:firework_charge`         | Cada estrela na grade soma a explosão vanilla dela, vinda do seu `Explosion`. Uma estrela sem ela não soma nada. Qualquer quantidade de estrelas |
| `maxPowder` | não         | int de `1` a `3`                         | `3`                                 | A maior quantidade de pólvora que a grade aceita                                                                                                 |

**Chaves de uma receita de estrela**

| Chave                 | Obrigatório | Valor                                                    | Padrão                                                                            | O que faz                                                                                                                                               |
| --------------------- | ----------- | -------------------------------------------------------- | --------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | sim         | `resourcedatapackloader:firework_star`                   | nenhum                                                                            | O tipo da receita                                                                                                                                       |
| `result`              | não         | objeto de item com `item` e `count`                      | `minecraft:firework_charge`, contagem `1`                                         | A estrela criada                                                                                                                                        |
| `powder`              | não         | objeto de item                                           | `minecraft:gunpowder`                                                             | Exatamente uma na grade cria uma nova estrela. Sem nenhuma, a grade desbota uma estrela do item resultado: seus corantes viram as cores de desbotamento |
| `shapes`              | não         | lista de objetos com `ingredient` e `shape`              | carga de fogo `large_ball`, pepita de ouro `star`, cabeça `creeper`, pena `burst` | As formas. Um `shapes` listado substitui a lista vanilla. No máximo um item de forma na grade                                                           |
| `shapes[].ingredient` | sim         | objeto de item                                           | nenhum                                                                            | O item que dá a forma                                                                                                                                   |
| `shapes[].shape`      | sim         | `small_ball`, `large_ball`, `star`, `creeper` ou `burst` | nenhum                                                                            | A forma vanilla que ele dá                                                                                                                              |
| `flicker`             | não         | objeto de item                                           | `minecraft:glowstone_dust`                                                        | Adiciona a cintilação vanilla. No máximo uma na grade                                                                                                   |
| `trail`               | não         | objeto de item                                           | `minecraft:diamond`                                                               | Adiciona o rastro vanilla. No máximo um na grade                                                                                                        |

Os corantes na grade dão as cores, como no vanilla. Um item de estrela de pacote mostra as mesmas cores e a mesma dica de forma de uma estrela vanilla. Um ingrediente que combina com duas chaves, como uma pólvora que também é uma estrela, combina com a primeira chave verificada, então ingredientes de pólvora e estrela sobrepostos não são suportados.

**O gatilho é um clique direito.** Arremessar e bater não são gatilhos, pois nenhuma chave de item os descreve. `cooldown` é a chave de item comum e vale depois de um lançamento. Um foguete com `explosions` fere as criaturas próximas exatamente como um foguete vanilla, e com uma lista vazia não causa dano algum. O impulso do élitro não está coberto.

### Itens derivados

*itens*

`<namespace>/items/*.json`

Um item derivado é um item próprio que roda sobre o comportamento de outro item. Dê o nome da base com `item`, do mesmo jeito que uma variante de entidade nomeia a sua com `entity`, e o arquivo recebe uma cópia da classe e dos campos desse item sob o nome de registro próprio. O item base não muda. A partir daí você altera campos com `set`, faz métodos devolverem valores fixos com `returns` e põe o item numa coleção de outra classe do mod com `addTo`. Um item de bloco como base é registrado no log e deixado de fora: copie o bloco com um bloco derivado, veja abaixo. O item pega o modelo de `assets/<ns>/models/item/<name>.json` como qualquer outro item.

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

| Chave         | Obrigatória | Valor                                           | Padrão | O que faz                                                                                                                                        |
| ------------- | ----------- | ----------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | sim         | `<mod>:<item>`                                  |        | O item a copiar. Ele precisa estar registrado quando o item derivado carrega, então use `requires` para um mod que o fornece                     |
| `set`         | não         | objeto de caminho de campo com ponto para valor | nenhum | Escreve campos da cópia. Veja `set` abaixo                                                                                                       |
| `returns`     | não         | objeto de nome de método para constante         | nenhum | Faz métodos da cópia devolverem uma constante. Veja `returns` abaixo                                                                             |
| `calls`       | não         | objeto de nome de método para script            | nenhum | Roda um script quando um método é chamado. Veja `calls` abaixo                                                                                   |
| `addTo`       | não         | `<fully.qualified.Class>.<member>`              | nenhum | Adiciona o item novo a uma coleção estática de outra classe. Veja `addTo` abaixo                                                                 |
| `name`        | não         | texto                                           | nenhum | O nome de exibição, como nas variantes de entidade. Uma entrada `returns` para `getItemStackDisplayName` tem prioridade sobre ele, e o log avisa |
| `creativeTab` | não         | nome da aba                                     | nenhum | A aba em que aparece                                                                                                                             |
| `requires`    | não         | lista de ids de mods                            | nenhum | Deixa o item de fora quando um mod listado não está carregado                                                                                    |
| `inherits`    | não         | o arquivo do item pai                           | nenhum | Pega as chaves do pai. Um `set` do filho substitui o do pai inteiro, não é mesclado                                                              |

Estas chaves mantêm o sentido habitual em um item derivado: `bauble`, `wornEffects`, `wornAttributes`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` e `needs`. Um item derivado com `cooldown`, `firework`, `runs`, `script`, `scriptFile` ou `needs` os executa com um clique direito, no ar ou sobre um bloco, depois do uso próprio do item base, e um script que retorna `"cancel"` pula a recarga.

Estas chaves não fazem nada em um item derivado, pois pertencem a uma classe de item do RDPL que a cópia não tem. Cada uma presente é registrada no log uma vez e ignorada: `type`, `variants`, `rolls`, `rollStore`, `locates`, `sleepingBag`, `container`, `containerItem`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket` e `passesTurn`. O efeito delas, quando existe, já está no item base, ou você o escreve com `set` e `returns`.

#### Nomeando campos e métodos

Campos e métodos são escritos com os nomes legíveis do vanilla, não com os ofuscados: `maxDamage`, `efficiency`, `getRarity`. O nome é procurado primeiro na classe do item base, depois em cada superclasse acima dela, e vale a primeira correspondência.

Um método que existe com várias listas de parâmetros precisa ser nomeado com os tipos dos parâmetros entre parênteses, usando os nomes simples das classes e sem espaços: `getItemStackDisplayName(ItemStack)`, ou `name(type,type)` para dois parâmetros. Um nome simples basta quando só um método tem esse nome. Se o nome for ambíguo, o log lista as opções. Um nome que não corresponde a nada é registrado no log e aquela entrada é pulada.

#### `set`

`set` é um objeto de caminhos de campo com ponto para valores. `"maxDamage": 2000` escreve o campo `maxDamage` na cópia. `"toolMaterial.enchantability": 30` entra no objeto guardado por `toolMaterial` e escreve ali. Campos estáticos nunca são escritos, porque todos os itens compartilhariam a mudança.

| Valor JSON           | Tipo do campo                                          | Observações                                                                                                     |
| -------------------- | ------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------- |
| número               | `int`, `long`, `short`, `byte`, `float`, `double`      | Só números inteiros para os tipos inteiros, e o valor precisa caber no tipo                                     |
| `true`, `false`      | `boolean`                                              |                                                                                                                 |
| string               | `String`, `char`                                       | Um `char` aceita uma string de um caractere                                                                     |
| string               | um enum                                                | Um nome de constante, em maiúsculas ou minúsculas                                                               |
| string               | `ResourceLocation`                                     | `mod:name`                                                                                                      |
| string               | `ItemStack`                                            | Uma pilha escrita do jeito que os arquivos do pacote escrevem pilhas em outros lugares. Ela não pode sair vazia |
| string               | uma entrada de registro como `Item`, `Block`, `Potion` | O nome de registro. Ela precisa estar registrada                                                                |
| array                | um array, ou uma `List`, `Set` ou `Collection`         | Cada elemento segue esta tabela. Um campo de coleção é substituído inteiro, nunca acrescentado                  |
| objeto               | qualquer outro objeto                                  | Um objeto aninhado, veja abaixo                                                                                 |
| string `<ns>:<item>` | qualquer outro objeto                                  | Reaproveita o objeto que o item derivado construiu naquele mesmo caminho, veja abaixo                           |

**Objetos aninhados.** Um objeto JSON em `set` tem as mesmas três chaves do arquivo: `set`, `returns` e `addTo`. Ele altera uma cópia do objeto que o campo guarda, então o item base e tudo o mais que compartilha esse objeto mantêm o original. É cópia na escrita: só os objetos ao longo de um caminho que você escreve são copiados, e cada outro campo continua apontando para o mesmo objeto da base.

Um material de ferramenta ou de armadura é copiado como uma nova constante de enum, com o item de reparo mantido. Qualquer outro enum como objeto aninhado é recusado, assim como um objeto de pacote `java.`. Arrays e coleções não são percorridos: um caminho não pode passar por eles, e um campo de coleção é substituído inteiro a partir de um array JSON.

Uma string `"<ns>:<item>"` no lugar de um objeto reaproveita o objeto daquele item derivado no mesmo caminho. Dois itens derivados podem compartilhar um mesmo material desse jeito, e o citado é construído primeiro.

**O que os construtores já copiaram.** `ItemTool`, `ItemSword` e `ItemArmor` leem o material uma vez no construtor e guardam os números em seus próprios campos. Mudar o material aninhado não muda esses. Defina-os no item: `maxDamage`, `efficiency`, `attackDamage`, `damageReduceAmount`, `toughness` e o nível de colheita dentro de `toolClasses`. Um material aninhado muda só o que é lido dele depois: a encantabilidade, o item de reparo e o nome do material da ferramenta.

#### `returns`

`returns` é um objeto de nome de método para a constante que o método passa a devolver. A cópia sobrescreve o método e devolve esse valor. Números, booleanos e strings são escritos direto. Um enum recebe o nome da constante, e uma pilha de item ou uma entrada de registro recebe o nome como string; eles são procurados depois que todos os itens foram registrados, então podem citar um item que carrega depois. Um nome que ainda não está registrado no fim é registrado no log e o comportamento base continua.

Um método é recusado, e a entrada deixada de fora, quando é estático, final, privado, de pacote fora do pacote da base, ou não tem valor de retorno. Uma constante do tipo errado também é recusada. Um objeto aninhado em `returns` funciona só para métodos sem argumentos: é uma cópia do que o método devolve, ajustada como um objeto de `set` aninhado, e a cópia é o que o método devolve.

#### `calls`

`calls` roda um script quando o jogo chama um método, em vez de devolver uma constante. As chaves nomeiam métodos como em `returns`, com os tipos dos parâmetros quando o nome é sobrecarregado. Cada valor é um script escrito como qualquer outro script do RDPL: `script` para código inline ou `scriptFile` para um arquivo em `scripts/`.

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

| Nome   | O que o script recebe                                                                                                                     |
| ------ | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | O próprio item                                                                                                                            |
| `args` | Um array JavaScript dos argumentos do método, em ordem                                                                                    |
| `rdpl` | A API de script. Ela usa o mundo que estiver entre os argumentos, ou a overworld se não houver nenhum, e o jogador que estiver entre eles |

O valor com que o script termina vira o resultado do método, convertido para o tipo de retorno: um número para um tipo numérico, `true` ou `false` para um booleano, um objeto da classe certa, ou uma string para uma pilha de item, um enum ou uma entrada de registro, do jeito que `returns` lê. Um script que termina sem valor (`undefined`), que falha ou que devolve um valor do tipo errado deixa o método base rodar, e o log diz isso uma vez por método. Um método sem valor de retorno é aceito aqui: o script roda no lugar dele, e o método base só roda se o script falhar.

O script roda só no servidor lógico. Quando um método é chamado no cliente, o método base roda. Um método é recusado, e a entrada deixada de fora, quando é estático, final, privado, ou de pacote fora do pacote da base. Quando um método é citado em `returns` e em `calls`, `calls` vence e o log diz isso.

#### `addTo`

`addTo` é `<fully.qualified.Class>.<member>`. O membro é um campo estático `Collection`, ou um getter estático sem argumentos escrito com os parênteses vazios, como `com.example.Registry.items()`. Quando tudo estiver registrado, o item novo é adicionado a essa coleção se ainda não estiver nela, e só quando o tipo de elemento da coleção aceita o item. Use para um mod que mantém a sua própria lista de itens, para que a cópia seja tratada como o original.

#### O que uma cópia não recebe

Uma cópia é um objeto separado com os campos da base copiados, então o seguinte não passa para ela:

- Verificações de identidade como `== ModItems.X`, e comparações de `getClass`. Código que testa pelo item base não reconhece a cópia.
- Registros indexados pelo item base: o modelo, o manipulador de cor, as entradas no dicionário de minérios, os subtipos do JEI e as receitas. Dê à cópia os seus próprios.
- Efeitos colaterais do construtor, como um registro que o construtor da base fez.
- Campos que não aparecem em `set`. Os mutáveis continuam compartilhados com a base, então uma lista ou mapa em um é a mesma lista ou mapa no outro.

Uma base com subtipos os mantém, com um modelo no metadado 0. Defina `"hasSubtypes": false` em `set` se a cópia for um item único.

#### Ordem e requires

Um item derivado cuja base é outro item derivado, ou que reaproveita o objeto de outro, é construído depois dele. Se itens derivados dependerem uns dos outros em um ciclo, todos são registrados no log e deixados de fora. Um item derivado cujo `requires` não é atendido é pulado, então uma base de outro mod precisa do mesmo `requires`. Um nome de item já registrado é pulado.

Três coisas deixam o item inteiro de fora: a base não existe, a base é um item de bloco (use um bloco derivado para isso), ou a classe base é final. Uma classe carregada por um class loader que não enxerga o RDPL também fica de fora.

#### Exemplo: item de Mod que guarda seus atributos em campos

Alguns mods guardam os números de um item em campos simples, ou num material que o item carrega. Um item derivado copia o item junto com esses campos, então uma variante não precisa de código. Copie o item e use `set` para definir os campos que quer mudar. Os nomes abaixo são um exemplo: `othermod`, `power_blade` e os nomes dos campos representam os de um mod real.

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

| Entrada        | O que muda                                                                                         |
| -------------- | -------------------------------------------------------------------------------------------------- |
| `maxDamage`    | Um campo inteiro                                                                                   |
| `attackDamage` | Um campo decimal                                                                                   |
| `toolMaterial` | Um campo que guarda um material de ferramenta. É um enum, então a string é o nome de uma constante |
| `repairStack`  | Um campo `ItemStack`, escrito como `mod:item` ou `mod:item:meta`                                   |

O item base mantém os seus próprios números. Coloque o ícone da cópia em `assets/mypack/textures/items/power_blade_plus.png` e o modelo em `assets/mypack/models/item/power_blade_plus.json`. A cópia não recebe receitas nem entradas do ore dictionary do base, então dê as suas próprias.

#### Blocos derivados

`<namespace>/blocks/*.json`

Um bloco derivado é um bloco próprio que roda sobre o comportamento de outro bloco. Funciona como um item derivado, com `block` no lugar de `item`: o arquivo recebe uma cópia da classe e dos campos do bloco base sob o nome de registro próprio, e o bloco base não muda. Um arquivo em `blocks/` com a chave `block` é lido como bloco derivado. O bloco é desenhado com o blockstate e os modelos do bloco base, e o item de um bloco derivado é uma cópia do item de bloco da base, sob o mesmo nome de registro, e mostra o modelo do item base. Uma base sem item gera um bloco derivado sem item.

```json
{
  "block": "minecraft:stone",
  "name": "Hard Stone",
  "set": { "blockHardness": 12.0, "blockResistance": 60.0, "lightValue": 4 }
}
```

| Chave         | Obrigatória | Valor                                           | Padrão | O que faz                                                                                                                      |
| ------------- | ----------- | ----------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------ |
| `block`       | sim         | `<mod>:<block>`                                 |        | O bloco a copiar. Ele precisa estar registrado quando o bloco derivado carrega, então use `requires` para um mod que o fornece |
| `set`         | não         | objeto de caminho de campo com ponto para valor | nenhum | Escreve campos da cópia, como o `set` de um item derivado                                                                      |
| `returns`     | não         | objeto de nome de método para constante         | nenhum | Faz métodos da cópia devolverem uma constante, como o `returns` de um item derivado                                            |
| `calls`       | não         | objeto de nome de método para script            | nenhum | Roda um script quando o jogo chama um método da cópia, como o `calls` de um item derivado                                      |
| `addTo`       | não         | `<fully.qualified.Class>.<member>`              | nenhum | Adiciona o novo bloco a uma coleção estática de outra classe, como o `addTo` de um item derivado                               |
| `name`        | não         | texto                                           | nenhum | O nome de exibição. Uma entrada `returns` para `getLocalizedName()` prevalece sobre ele                                        |
| `creativeTab` | não         | nome da aba                                     | nenhum | A aba em que aparece                                                                                                           |
| `requires`    | não         | array de ids de mod                             | nenhum | Deixa o bloco de fora quando um mod listado não está carregado                                                                 |
| `inherits`    | não         | o arquivo do bloco pai                          | nenhum | Recebe as chaves do pai. Um `set` do filho substitui o do pai inteiro, não é mesclado                                          |

Nomes de campo e de método, objetos aninhados e as regras do que uma cópia não recebe são os de um item derivado acima. Um nome de bloco já registrado é ignorado. Um bloco derivado não precisa de arquivos de modelo próprios, e uma entrada de receita ou de dicionário de minérios da base não é copiada.

Uma cópia de um bloco `container` ou detector do pacote se comporta como sua base, mas os vínculos de contêiner não são copiados: eles ficam com a base. Uma cópia de detector dispara o nome de detector da base. O log avisa sobre ambos.

`calls` em um bloco derivado nomeia métodos da classe do bloco pelos seus nomes em tempo de execução, com os tipos dos parâmetros quando o nome é sobrecarregado, e cada valor é um script, exatamente como em um item derivado. O bloco abaixo responde a um clique direito e define a própria dureza por um script.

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

| Nome   | O que o script recebe                                                                                                                                                                          |
| ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | O bloco derivado                                                                                                                                                                               |
| `args` | Um array JavaScript dos argumentos do método, em ordem                                                                                                                                         |
| `rdpl` | A API de script. Ela usa o mundo que estiver entre os argumentos (um `World`, ou um `IBlockAccess` que seja um mundo), ou a overworld se não houver nenhum, e o jogador que estiver entre eles |

O resultado é convertido para o tipo de retorno do método, e um script que devolve `undefined`, que falha ou que devolve o tipo errado deixa o método base rodar, como em um item derivado. O script roda só no servidor lógico; uma chamada feita no cliente roda o método base.

#### Mensagens do log

`{}` representa um nome ou valor que o log preenche. Para um bloco derivado, as linhas que dizem `Derived item {}` passam a ler `Derived block {}`.

| Mensagem                                                                                                                  | O que significa                                                                                 |
| ------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` está ausente ou não é um nome de item                                                    |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set` ou `returns` não é um objeto                                                              |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Uma chave da lista acima está num item derivado                                                 |
| `An item named {} is already registered, skipping the pack definition`                                                    | O nome de registro já está em uso                                                               |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | O item base não existe; adicione `requires` para o mod dele                                     |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | A base é um item de bloco; faça um bloco derivado a partir do bloco dela                        |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | A classe base é final                                                                           |
| `Derived item {} is based on {}, which is loaded by a class loader that cannot see RDPL, so it cannot be copied`          | A classe base vem de um loader que o RDPL não alcança                                           |
| `Could not make a class for derived item {}`                                                                              | Falhou a definição da classe da cópia; o stack trace segue                                      |
| `Derived item {} could not be made, leaving it out`                                                                       | Outro erro impediu o item; o stack trace segue                                                  |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Um ciclo entre bases ou objetos reaproveitados; cada item nele é deixado de fora                |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` e uma entrada `getItemStackDisplayName` em `returns` estão ambos definidos               |
| `{} has no field named {}`                                                                                                | Um caminho em `set` não nomeia campo algum                                                      |
| `{} has no method named {}`                                                                                               | Um nome em `returns` ou `calls` não corresponde a método algum                                  |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Um método sobrecarregado precisa de `name(type,type)`                                           |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Duas chaves de `returns` nomeiam o mesmo método                                                 |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | O método é recusado: é estático, final, privado, de pacote, ou não devolve nada                 |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | A constante é do tipo errado para o método                                                      |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Uma pilha ou entrada de registro em `returns` cita algo que nunca foi registrado                |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Um objeto aninhado em um método com parâmetros                                                  |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | Não há objeto de origem para copiar                                                             |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | O método é recusado: é estático, final, privado ou de pacote                                    |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | O valor de `calls` não é um objeto com um `script` ou um `scriptFile`                           |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Um método é citado nas duas chaves, e só o script roda                                          |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Duas chaves de `calls` citam o mesmo método                                                     |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | O script não compilou ou gerou um erro, registrado uma vez por método                           |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | O valor não pode ser convertido para o tipo de retorno do método, registrado uma vez por método |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | O método devolveu null na base                                                                  |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | Chamar o método na base falhou                                                                  |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | Escrever um campo falhou; a causa segue                                                         |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Um caminho passa por um campo que é null                                                        |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | O caminho termina em um campo estático                                                          |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Um objeto aninhado em um campo que é null                                                       |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | O valor não cabe no tipo do campo; veja a tabela de valores                                     |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Um objeto reaproveitado não existe naquele caminho                                              |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Um caminho ou objeto aninhado entra em um array ou coleção                                      |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Um enum que não é material, ou um objeto `java.`, como objeto aninhado                          |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Um objeto aninhado tem uma chave além de `set`, `returns` e `addTo`                             |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Um `set` ou `returns` aninhado não é um objeto                                                  |
| `Could not make a material named {} for derived item {}`                                                                  | Falhou a cópia do material de ferramenta ou armadura                                            |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` não tem classe e membro                                                                 |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | O membro não foi encontrado                                                                     |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | O membro não é uma coleção                                                                      |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | O tipo de elemento da coleção não aceita o item                                                 |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` falhou, por exemplo a classe não existe                                                 |
| `Registered {} derived item(s) from packs`                                                                                | A linha de resumo, com a quantidade de itens criados                                            |
| `Derived block {} is based on {}, which nothing registers, leaving it out`                                                | O bloco base não existe, adicione `requires` para o mod dele                                    |
| `A block named {} is already registered, skipping the pack definition`                                                    | O nome de registro do bloco já está em uso                                                      |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | O nome de registro de um bloco derivado já está em uso por um item                              |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | O bloco base não tem item, então o bloco derivado não ganha nenhum                              |
| `Registered {} derived block(s) from packs`                                                                               | A linha de resumo, com a quantidade de blocos criados                                           |

### Chaves de variantes de itens

*itens*

| Chave        | Obrigatória | Valor                                    | Padrão   | O que faz                                                                                                                                                                                                                     |
| ------------ | ----------- | ---------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`       | sim         | 0 a 15                                   |          | O valor de metadados que esta variante reivindica                                                                                                                                                                             |
| `maxSize`    | não         | 1 a 64                                   | `64`     | Tamanho da pilha                                                                                                                                                                                                              |
| `rarity`     | não         | `common`, `uncommon`, `rare`, `epic`     | `common` | Cor do nome na dica                                                                                                                                                                                                           |
| `healAmount` | food, drink | int, meias coxinhas                      | `0`      | Fome restaurada                                                                                                                                                                                                               |
| `saturation` | food, drink | float                                    | `0.0`    | Saturação restaurada                                                                                                                                                                                                          |
| `oreDict`    | não         | lista de nomes do dicionário de minérios | nenhum   | Nomes do dicionário de minérios sob os quais esta variante é registrada                                                                                                                                                       |
| `potion`     | food, drink | `potion,duration,amplifier`              | nenhum   | Um efeito aplicado quando a variante é comida ou bebida. Uma quarta parte, `true`, o torna ambiente. Um efeito benéfico é citado na dica                                                                                      |
| `potions`    | food, drink | lista de objetos                         | nenhum   | Vários efeitos aplicados quando a variante é comida ou bebida, cada um com `potion` (um nome de efeito), `duration` (ticks, `200`), `amplifier` (`0`) e `chance` (porcentagem, `100`; cada entrada sorteia por conta própria) |

### Armas

*itens*

Um item pode alcançar mais longe que os `3.0` blocos do jogo, ferir as criaturas ao redor do seu alvo ou percorrer uma sequência de golpes. As chaves ficam no arquivo do item, ao lado de `attackSpeed`. O exemplo omite as outras chaves.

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

`attackReach` é o alcance de um golpe com o item na mão principal, em blocos, acima de `0` e no máximo `64`. Vale também para o clique direito em criaturas. O modo criativo mantém seu alcance extra por cima, e um bloco só é alcançado até onde o jogo permite.

`sweep` fere as outras criaturas ao redor do alvo quando um golpe acerta com força total, ou seja, acima de 90% do tempo de recarga do ataque. Ele aceita estas chaves:

| Chave    | Obrigatória | Valor                          | Padrão | O que faz                                         |
| -------- | ----------- | ------------------------------ | ------ | ------------------------------------------------- |
| `shape`  | não         | `box`, `arc`, `line`, `circle` | `box`  | A forma que escolhe as criaturas. Veja abaixo     |
| `reach`  | não         | float, de 0.1 a 64             | `3.0`  | Até onde a forma alcança, em blocos               |
| `angle`  | não         | float, de 1 a 360              | `90.0` | Em `arc`, a abertura do leque em graus            |
| `width`  | não         | float, de 0.1 a 64             | `1.0`  | Em `line`, a largura da faixa em blocos           |
| `damage` | não         | float, de 0 a 10               | `0.5`  | A parte do dano do golpe que cada criatura recebe |

- `box` é o golpe em área do próprio jogo: criaturas ao lado do alvo, a no máximo `attackReach` blocos do jogador, o do item (`3.0` sem ele). As outras chaves são ignoradas.
- `arc` é um leque na frente do jogador, com `angle` graus de abertura e `reach` blocos de comprimento, para criaturas mais ou menos na altura do jogador.
- `line` é uma faixa de `width` blocos de largura ao longo da linha de visão do jogador, com `reach` blocos de comprimento.
- `circle` são todas as criaturas a no máximo `reach` blocos do jogador, mais ou menos na altura dele, na frente ou atrás.

`combo` faz os golpes dados com no máximo `window` ticks entre si percorrerem `steps`, um passo por golpe, e recomeçarem depois do último:

| Chave    | Obrigatória | Valor                   | Padrão | O que faz                                                          |
| -------- | ----------- | ----------------------- | ------ | ------------------------------------------------------------------ |
| `window` | não         | int, ticks, no mínimo 1 | `30`   | O maior intervalo entre dois golpes que ainda conta como sequência |
| `steps`  | sim         | lista de passos         |        | Um passo por golpe. Pelo menos um                                  |

Cada passo aceita estas chaves:

| Chave    | Obrigatória | Valor             | Padrão            | O que faz                                                             |
| -------- | ----------- | ----------------- | ----------------- | --------------------------------------------------------------------- |
| `damage` | não         | float, de 0 a 100 | `1.0`             | Multiplica o dano do golpe antes da armadura                          |
| `sweep`  | não         | objeto            | o `sweep` do item | Substitui o `sweep` do item neste golpe, com as mesmas chaves de cima |

Só um golpe com força total avança um combo ou varre. Um golpe mais fraco reinicia o combo e não recebe nem o dano do passo nem uma varredura. O progresso fica guardado por jogador na memória e nunca é salvo. Sair do jogo, trocar de item ou deixar `window` esgotar o reinicia. Uma varredura nunca fere o jogador, o alvo, aliados, espectadores nem suportes de armadura marcadores, e cada criatura recebe `damage` vezes o golpe depois do multiplicador do passo. Um golpe cujo dano base não supera o último dano do alvo é descartado pela resistência a dano antes de o multiplicador do passo ser aplicado, então um passo não pode aumentá-lo; isso só importa com velocidade de ataque 2 ou mais.

`fireSeconds` põe o alvo em chamas por esse número de segundos a cada golpe do item que acerta, em segundos inteiros, `0` ou mais. `fireSkips` lista os mobs que nunca são postos em chamas, por id ou tipo (`"fireSkips": ["#skeleton"]` com um `finisher` em esqueletos), escrito como `finisher.targets`; sem `fireSeconds` ele não faz nada e o log avisa isso.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` lista efeitos sorteados a cada golpe que acerta. Cada entrada sorteia o próprio `chance` uma vez por golpe. A poção vai para o alvo; com um `radius` acima de 0, ela também vai para cada criatura dentro desse número de blocos do alvo, nunca para o jogador, companheiros de equipe, espectadores ou suportes de armadura marcadores. `extraDamage` é somado ao golpe no alvo e causado separadamente a cada uma dessas criaturas, então o alvo nunca é atingido duas vezes. O dano em área não dispara o item de novo. `swept` também dá a poção a cada criatura que um `sweep` feriu.

| Chave         | Obrigatório | Valores               | Padrão  | Significado                                                                                             |
| ------------- | ----------- | --------------------- | ------- | ------------------------------------------------------------------------------------------------------- |
| `potion`      | não         | id de poção           | nenhum  | O efeito a aplicar. Deixe de fora para apenas dano; uma entrada sem `potion` nem `extraDamage` é pulada |
| `duration`    | não         | int, ticks, 1 ou mais | `100`   | Quanto tempo o efeito dura                                                                              |
| `amplifier`   | não         | int, 0 ou mais        | `0`     | O nível do efeito menos um                                                                              |
| `chance`      | não         | float, 0 a 1          | `1.0`   | Chance por golpe acertado                                                                               |
| `radius`      | não         | float, 0 a 16         | `0`     | `0` significa só o alvo                                                                                 |
| `extraDamage` | não         | float, 0 a 100        | `0`     | Somado ao golpe e causado a cada criatura no raio                                                       |
| `swept`       | não         | `true` ou `false`     | `false` | Também aplica a poção às criaturas que um `sweep` feriu                                                 |
| `particles`   | não         | nome de partícula     | nenhum  | Partículas em cada criatura afetada, vistas por todos os clientes                                       |
| `sound`       | não         | id de som             | nenhum  | Tocado uma vez no alvo                                                                                  |

`unbreakable` remove a durabilidade do item, então ele nunca se desgasta e não mostra barra. `noBlockBreak` impede que um bloco quebre enquanto o item está na mão principal, em sobrevivência e no criativo. Os dois funcionam em itens RDPL e em itens derivados.

`finisher` acrescenta um golpe de acabamento depois que o golpe do próprio jogo acerta. O golpe do jogo continua inteiro: o recuo, a varredura e o desgaste da durabilidade, e a morte ainda é creditada ao jogador, então a experiência e os drops de morte por jogador vêm como de costume. No fim do tick do servidor, cada alvo que ainda está vivo tem o tempo de recarga de dano zerado, recebe a vida e o dano do acabamento, e é empurrado. Um alvo que morreu, foi descarregado ou foi removido até então é pulado.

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

| Chave        | Obrigatória | Valor                                    | Padrão    | O que faz                                                                                                                                                                    |
| ------------ | ----------- | ---------------------------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | sim         | lista de ids de entidade                 |           | Os mobs que recebem o golpe de acabamento. Liste cada esqueleto pelo id; as categorias `#monster`, `#creature`, `#ambient`, `#water_creature` e `#skeleton` também funcionam |
| `health`     | não         | float acima de 0                         | nenhum    | Primeiro define a vida do alvo como este valor                                                                                                                               |
| `damage`     | não         | float acima de 0                         | nenhum    | Em seguida causa este dano fixo, sem um atacante                                                                                                                             |
| `damageType` | não         | nome de fonte de dano                    | `generic` | A fonte desse dano: `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor`, `generic`, `fireworks`, ou qualquer outro nome                                    |
| `push`       | não         | `{ "horizontal": 0.0, "vertical": 0.0 }` | `0`, `0`  | Um impulso lateral aleatório de até `horizontal` para qualquer lado e um impulso para cima de até `vertical`, cada um de 0 a 64                                              |

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` funciona em itens `tool`. Segurar o uso carrega, e soltar lança o jogador na direção em que ele olha, em proporção a quanto tempo ele segurou (até `maxTicks`); soltar antes de `minTicks` não faz nada. Carregar deixa o andar mais lento, como puxar um arco. `landingSlam` funciona em qualquer item com chaves de arma: enquanto o item está na mão principal, o tempo no ar é contado, e ao pousar depois de pelo menos `minAirTicks`, cada criatura dentro de `radius` blocos, exceto o jogador, companheiros de equipe, espectadores e suportes de armadura de marcador, sofre dano de `damage` vezes o tempo no ar sobre `fullAirTicks` (no máximo 1), recebe a poção, é empurrada para longe e erguida. Um pulo comum fica em cerca de 12 ticks no ar, então mantenha `minAirTicks` acima disso, a menos que todo pulo deva causar o impacto. As duas chaves são independentes.

| Chave                      | Obrigatório | Valores              | Padrão | Significado                                                                            |
| -------------------------- | ----------- | -------------------- | ------ | -------------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | não         | int, 0 ou mais       | `10`   | Ticks segurando antes que soltar lance o jogador                                       |
| `chargeLeap.maxTicks`      | não         | int, 1 ou mais       | `40`   | Ticks segurando para o lançamento completo; abaixo de `minTicks`, sobe para `minTicks` |
| `chargeLeap.upward`        | não         | float, 0 a 8         | `1.25` | Velocidade para cima com carga total                                                   |
| `chargeLeap.forward`       | não         | float, 0 a 8         | `1.0`  | Velocidade para a frente com carga total                                               |
| `chargeLeap.cooldown`      | não         | int ticks, 0 ou mais | `0`    | Recarga do item depois de um lançamento                                                |
| `chargeLeap.onGround`      | não         | `true` ou `false`    | `true` | A carga começa e lança só enquanto o jogador está em pé no chão                        |
| `landingSlam.radius`       | não         | float, 0.5 a 32      | `6`    | Blocos ao redor do jogador                                                             |
| `landingSlam.damage`       | não         | float, 0 a 1000      | `0`    | Dano com o tempo de ar total                                                           |
| `landingSlam.minAirTicks`  | não         | int, 1 ou mais       | `5`    | Tempo no ar necessário para um impacto                                                 |
| `landingSlam.fullAirTicks` | não         | int, 1 ou mais       | `35`   | Tempo no ar para dano total; abaixo de `minAirTicks`, sobe para ele                    |
| `landingSlam.potion`       | não         | id de poção          | nenhum | Efeito dado a cada criatura atingida                                                   |
| `landingSlam.duration`     | não         | int ticks, 1 ou mais | `100`  | Duração do efeito                                                                      |
| `landingSlam.amplifier`    | não         | int, 0 ou mais       | `0`    | O nível do efeito menos um                                                             |
| `landingSlam.knockback`    | não         | float, 0 a 16        | `0`    | Empurrão para longe do jogador; a resistência a knockback reduz                        |
| `landingSlam.lift`         | não         | float, 0 a 4         | `0`    | Empurrão para cima em cada criatura                                                    |
| `landingSlam.particles`    | não         | nome de partícula    | nenhum | Partículas aos pés do jogador, vistas por todos os clientes                            |
| `landingSlam.sound`        | não         | id de som            | nenhum | Tocado uma vez aos pés do jogador                                                      |

## Fluidos

*blocos e itens*

`<namespace>/fluids/*.json`

O caminho do arquivo é o nome de registro do fluido, a menos que `name` o substitua.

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

| Chave         | Obrigatória | Valor                                         | Padrão                   | O que faz                                                                                                                                                                                                                                                                                                                                                                       |
| ------------- | ----------- | --------------------------------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | não         | texto                                         | o nome do arquivo        | O nome de registro do fluido                                                                                                                                                                                                                                                                                                                                                    |
| `still`       | não         | caminho de textura                            | água parada do vanilla   | Textura do fluido parado                                                                                                                                                                                                                                                                                                                                                        |
| `flow`        | não         | caminho de textura                            | água corrente do vanilla | Textura do fluido corrente                                                                                                                                                                                                                                                                                                                                                      |
| `color`       | não         | cor hex                                       | nenhum                   | Cor aplicada a essas texturas                                                                                                                                                                                                                                                                                                                                                   |
| `bucket`      | não         | booleano                                      | `true`                   | `true`: registra um balde para ele. `false`: nenhum balde é registrado                                                                                                                                                                                                                                                                                                          |
| `luminosity`  | não         | 0 a 15                                        | `0`                      | Luz emitida                                                                                                                                                                                                                                                                                                                                                                     |
| `density`     | não         | int                                           | `1000`                   | Negativa flutua para cima, como um gás                                                                                                                                                                                                                                                                                                                                          |
| `temperature` | não         | int, kelvin                                   | `300`                    | A água é 300, a lava 1300                                                                                                                                                                                                                                                                                                                                                       |
| `viscosity`   | não         | int                                           | `1000`                   | Quão devagar ele flui. A água é 1000, a lava 6000                                                                                                                                                                                                                                                                                                                               |
| `gaseous`     | não         | booleano                                      | `false`                  | `true`: tratado como gás. `false`: não é                                                                                                                                                                                                                                                                                                                                        |
| `creativeTab` | não         | nome da aba                                   | nenhum                   | A aba em que o balde aparece. O bloco do fluido vai na mesma aba; uma aba citada aqui que nenhum arquivo define é criada                                                                                                                                                                                                                                                        |
| `rarity`      | não         | `common`, `uncommon`, `rare`, `epic`          | `common`                 | A raridade do fluido                                                                                                                                                                                                                                                                                                                                                            |
| `overlay`     | não         | caminho de textura                            | nenhum                   | Textura desenhada em um lado do fluido que encosta numa face sólida, como vidro                                                                                                                                                                                                                                                                                                 |
| `fillSound`   | não         | nome de som                                   | o som de encher balde    | Tocado quando o fluido é recolhido. Um som que não existe é registrado no log e o padrão é usado                                                                                                                                                                                                                                                                                |
| `emptySound`  | não         | nome de som                                   | o som de esvaziar balde  | Tocado quando o fluido é derramado, com a mesma regra de reserva                                                                                                                                                                                                                                                                                                                |
| `isFinite`    | não         | booleano                                      | `false`                  | `true`: o fluido no mundo tem uma quantidade fixa que se espalha e se afina em vez de fluir de uma fonte. Das configurações de `block`, apenas `potions`, `quantaPerBlock` e a velocidade de fluxo se aplicam, mas as demais regras em [Fluxo](#fluxo), [Criaturas](#criaturas), [Itens no chão](#itens-no-chão) e [Reações](#reações) não o alcançam. `false`: um fluido comum |
| `block`       | não         | objeto ou `false`                             |                          | `false`: o fluido não ganha bloco no mundo, veja abaixo. Um objeto: o bloco do fluido. `material` (`water`), `flammability` (`0`), `fireSpread` (`0`), `quantaPerBlock` (`0`), `potions` (nenhum, uma lista de efeitos dados a tudo o que estiver nele, cada um escrito como `potion,duration,amplifier` com uma quarta parte opcional `true` para um efeito ambiente)          |
| `requires`    | não         | lista de ids de mods ou namespaces de pacotes | nenhum                   | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                        |

Um fluido com `"block": false` não tem bloco no mundo. Ele existe para tanques, receitas e baldes, e o seu balde não pode ser esvaziado no mundo. Deixar `block` de fora, ou escrever um objeto, se comporta como antes.

```json
{
  "name": "mist",
  "block": false,
  "still": "mypack:blocks/mist_still",
  "flow": "mypack:blocks/mist_flow"
}
```

### Fluxo

As chaves de fluxo ficam em `block`, ao lado de `material`. Uma chave omitida mantém o valor do próprio fluido, então um fluido sem nenhuma delas flui como flui hoje.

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

| Chave         | Obrigatória | Valor           | Padrão                       | O que faz                                                                                                                                                                                                                                                                                                                                                              |
| ------------- | ----------- | --------------- | ---------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | não         | int, 1 ou mais  | a partir de `viscosity`      | Ticks entre os passos do fluxo. Tem prioridade sobre `viscosity` só para o fluxo                                                                                                                                                                                                                                                                                       |
| `spread`      | não         | int, de 1 a 15  | a partir de `quantaPerBlock` | Blocos que uma fonte alcança para os lados. Tem prioridade sobre `quantaPerBlock`. As versões modernas param em 7 e registram um aviso                                                                                                                                                                                                                                 |
| `infinite`    | não         | booleano        | `false`                      | `true`: duas fontes ao lado de um bloco que flui, com sólido ou uma fonte além dele, criam uma nova fonte. `false`: não criam                                                                                                                                                                                                                                          |
| `byDimension` | não         | lista de linhas | nenhum                       | A primeira linha cujas `dimensions` batem, e cujas `environments` batem quando ela as define, vence. Cada linha exige `dimensions` e pode definir `environments`, `flowTicks`, `spread` e `infinite`. Uma chave omitida volta ao valor do fluido                                                                                                                       |
| `rain`        | não         | objeto          | nenhum (desligado)           | Transforma um bloco fluindo deste fluido em uma fonte enquanto chove sobre ele, a céu aberto, em um bioma que tem chuva. Mesmos membros de `rain` em um arquivo de regras de fluido (`biomes`, `dimensions`, `chance`, `maxLevel`, `minHeight`, `maxHeight`, `seaLevel`, `inClaims`), com `maxLevel` até 15. Funciona para fluidos cujo `material` é `water` ou `lava` |
| `infiniteIn`  | não         | objeto          | nenhum                       | `biomes` e/ou `dimensions`: onde duas fontes ao lado de um bloco que flui criam uma nova fonte mesmo com `infinite` em `false`. Soma-se a `infinite`, nunca o remove                                                                                                                                                                                                   |

### Criaturas

As chaves de criatura ficam em `block.creatures` e se aplicam a entidades vivas no fluido. Uma chave omitida mantém o que o material do fluido faz hoje.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| Chave         | Obrigatória | Valor            | Padrão                                             | O que faz                                                                                                                                                                                                                                                         |
| ------------- | ----------- | ---------------- | -------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | não         | float            | nenhum, 4 na lava                                  | Dano a cada tick de `damageEvery`. Em material lava, definir `damage` ou `fireSeconds` desliga a queimadura de lava embutida, então estas chaves decidem sozinhas                                                                                                 |
| `damageEvery` | não         | int, 1 ou mais   | `20`                                               | Ticks entre os golpes, contados pelo contador de ticks da entidade                                                                                                                                                                                                |
| `damageType`  | não         | texto            | `generic`                                          | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor` ou `generic`. Na 1.12.2, qualquer outro nome cria uma fonte de dano com esse nome. As versões modernas aceitam um id de tipo de dano, e um id desconhecido registra um erro e usa `generic` |
| `fireSeconds` | não         | int, 0 ou mais   | `0`, ou 15 na lava                                 | Põe a entidade em chamas por este número de segundos. Entidades imunes a fogo pulam isso                                                                                                                                                                          |
| `drown`       | não         | booleano         | `true` na água, senão `false`                      | `true`: o ar acaba com a cabeça no fluido, e a barra de ar aparece. `false`: o ar não acaba                                                                                                                                                                       |
| `swim`        | não         | booleano         | `true` na água, senão `false`                      | `true`: movimento de nado. Também apaga o fogo e zera a distância de queda, como a água faz. `false`: nenhum desses efeitos                                                                                                                                       |
| `push`        | não         | float, 0 ou mais | o empuxo do fluxo da água na água, senão desligado | Empurra a entidade ao longo do fluxo nesta escala. `0` é desligado                                                                                                                                                                                                |
| `drag`        | não         | float, 0 a 1     | nenhum                                             | Multiplica o movimento da entidade a cada tick. `0.6` dá a lentidão da lava em qualquer versão                                                                                                                                                                    |

### Itens no chão

As chaves de item ficam em `block.items` e se aplicam a itens largados caídos no fluido. Uma chave omitida mantém o que o material do fluido faz hoje.

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| Chave      | Obrigatória | Valor                | Padrão                        | O que faz                                                                                            |
| ---------- | ----------- | -------------------- | ----------------------------- | ---------------------------------------------------------------------------------------------------- |
| `burn`     | não         | booleano             | `true` na lava, senão `false` | `true`: dano de queimadura até o item ser destruído. `false`: nenhum dano de queimadura              |
| `dissolve` | não         | float, 0 a 1         | `0`                           | Chance a cada verificação de o item ser destruído. Uma verificação a cada tick em que o item se move |
| `immune`   | não         | lista de ids de item | nenhum                        | Itens que queimadura e dissolução deixam em paz. Deriva e flutuação ainda os movem                   |
| `drift`    | não         | float                | nenhum                        | Empurrão extra ao longo do fluxo. Um fluido parado não tem fluxo, então a deriva não faz nada ali    |
| `buoyancy` | não         | float                | nenhum                        | Somado ao movimento para cima a cada tick. `0.05` vence a gravidade                                  |

Em 26.1.2, um item largado afunda em um fluido quando nenhuma chave está definida. Veja Notas de versão.

### Reações

As reações ficam em `block.reactions` como uma lista de regras. Uma regra procura um bloco ou fluido tocando o fluido e muda algo quando encontra um. As regras são testadas na ordem da lista, e no máximo uma regra dispara por verificação. Uma regra que não passa no seu `chance` deixa a próxima tentar.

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

| Chave            | Obrigatória | Valor                                                   | Padrão        | O que faz                                                                                                                                                                                                                                                                                                                                                                                            |
| ---------------- | ----------- | ------------------------------------------------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`       | sim         | id de bloco, id de fluido, `#tag` ou uma lista destes   | nenhum        | O bloco ou fluido que a regra procura. Um id de fluido bate tanto com a sua fonte quanto com os blocos que fluem. Uma entrada que não nomeia nada registra um erro, e uma regra sem entrada utilizável é descartada                                                                                                                                                                                  |
| `faces`          | não         | lista de `down`, `up`, `north`, `south`, `west`, `east` | todas as seis | Quais lados do fluido contam. Vale a primeira que bater, nessa ordem                                                                                                                                                                                                                                                                                                                                 |
| `chance`         | não         | float, 0 a 1                                            | `1`           | Sorteado a cada verificação. Uma falha deixa a próxima regra tentar                                                                                                                                                                                                                                                                                                                                  |
| `interval`       | não         | int, 20 ou mais                                         | desligado     | Reverifica um contato parado a cada tantos ticks. Sem ele, uma poça parada não reage; veja as notas abaixo                                                                                                                                                                                                                                                                                           |
| `becomes`        | não         | estado de bloco                                         | nenhum        | Em que o bloco tocado se transforma                                                                                                                                                                                                                                                                                                                                                                  |
| `drops`          | não         | booleano                                                | `false`       | `true`: o bloco tocado larga seus itens quando `becomes` o substitui. `false`: não larga itens                                                                                                                                                                                                                                                                                                       |
| `source`         | não         | estado de bloco                                         | nenhum        | Em que este ponto se transforma quando é uma fonte. `minecraft:air` consome o fluido                                                                                                                                                                                                                                                                                                                 |
| `flowing`        | não         | estado de bloco                                         | nenhum        | Em que este ponto se transforma quando está fluindo                                                                                                                                                                                                                                                                                                                                                  |
| `explosion`      | não         | objeto                                                  | nenhum        | Uma explosão. `power` (um float acima de 0, obrigatório), `fire` (`false`), `grief` (`true`), `at` (`touching` ou `self`, padrão `touching`). Com `grief` como `false`, fere entidades e deixa os blocos                                                                                                                                                                                             |
| `sound`          | não         | id de som                                               | nenhum        | Tocado no ponto                                                                                                                                                                                                                                                                                                                                                                                      |
| `particles`      | não         | nome de partícula                                       | nenhum        | Enviado pelo servidor no ponto                                                                                                                                                                                                                                                                                                                                                                       |
| `function`       | não         | id de função ou objeto                                  | nenhum        | Executada no ponto, na sua dimensão, com nível de permissão 2, sem saída. A forma de objeto aceita `runs`, `script` ou `scriptFile`, `args` e `include`, todos opcionais. A função roda primeiro, depois o script, com `pos` e `state` vinculados, como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). Um script que falha é registrado no log e não altera nada |
| `dimensions`     | não         | lista de nomes de dimensão                              | qualquer      | A regra só é testada nestas dimensões. Mesmos nomes de `byDimension`                                                                                                                                                                                                                                                                                                                                 |
| `environments`   | não         | lista de nomes de ambiente                              | qualquer      | A regra só é testada onde um destes ambientes está ativo no fluido. Quando `dimensions` também é definido, os dois precisam bater                                                                                                                                                                                                                                                                    |
| `respectsClaims` | não         | booleano                                                | `false`       | `true`: a reação não coloca nada em um chunk com claim                                                                                                                                                                                                                                                                                                                                               |

Uma regra sem nenhum de `becomes`, `source`, `flowing`, `explosion`, `sound`, `particles` ou `function` é descartada com um erro.

Uma poça parada não reage a menos que uma regra defina `interval`. Sem ele, uma regra é verificada quando o fluido flui, é colocado ou um vizinho muda, o que basta para um bloco encostado em uma poça. Com `interval`, o servidor encontra os contatos parados por tick aleatório e os mantém em uma lista de observação, reverificando cada um a cada `interval` ticks até o contato sumir. Um contato já presente quando o mundo carrega é achado após cerca de 1365 ticks (68 segundos) em média. Ticks aleatórios precisam de um jogador por perto, e um `randomTickSpeed` de 0 interrompe a busca. A lista de observação não é salva, então a busca recomeça após um reinício.

As reações usam um orçamento que zera a cada tick: 16 pontos por chunk e 256 por dimensão por padrão, ambos definidos na config. Uma troca de bloco custa 1, uma função 4 e uma explosão 16. Uma verificação acima do orçamento é tentada de novo no tick seguinte. Uma reação cujo custo é maior que o orçamento inteiro roda sozinha em um chunk que ainda não gastou nada. Quando a lista de observação está cheia, no seu padrão de 4096 por dimensão, a verificação é descartada e um aviso é registrado uma vez por sessão. A config pode aumentar ou diminuir esses limites.

Nomes que começam com `#` são tags. Nas versões modernas, batem com uma tag de bloco, como `#minecraft:logs`. A 1.12.2 não tem tags de bloco, então lá o `#` lê um nome do dicionário de minérios, e uma pequena tabela associa as tags vanilla que têm um, como `#minecraft:logs` a `logWood`. Um `#` desconhecido registra um erro e não bate com nada.

### Regras sobre água e lava

`<namespace>/fluid_rules/*.json`

Um arquivo aqui liga reações à água ou à lava vanilla, sem mixin. Sua chave `fluid` nomeia o fluido, `minecraft:water` ou `minecraft:lava`, e `reactions` aceita a mesma lista da tabela Reações acima. Uma regra em fluido vanilla não tem `interval`, já que a RDPL não tem um timer que possa usar nesses fluidos. Uma regra dispara quando um contato é feito ou muda, e a mistura de água e lava do próprio vanilla roda antes, o que um pacote não consegue impedir.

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

Um fluido do pacote não precisa deste arquivo para os seus próprios contatos. Suas `reactions` já nomeiam o fluido vanilla que ele encontra.

Com `rain`, a chuva transforma água rasa em fontes. Cada vez que o vanilla escolhe uma coluna para neve ou um caldeirão em um chunk carregado perto de um jogador e está chovendo ali, a água que flui no topo dessa coluna, sob céu aberto, pode virar fonte. Quando vários arquivos têm `rain`, vale o primeiro que corresponde à coluna.

Estas regras funcionam com `vanillaClients`. São só estado do servidor, então um cliente simples não precisa de nada do pacote. Uma regra que nomeia um bloco que o servidor não registra é descartada com o seu erro.

| Chave                 | Obrigatória | Valor                     | Padrão             | O que faz                                                                                                                                                                                                                              |
| --------------------- | ----------- | ------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | não         | objeto                    | nenhum (vanilla)   | `fluid` precisa ser `minecraft:water`. Duas fontes ao lado de um bloco que flui criam uma terceira só nos lugares listados; em outros, nunca. Chave omitida: regra vanilla em todo lugar. Arquivos de lava a ignoram com um erro.      |
| `infinite.biomes`     | não         | lista de textos           | qualquer bioma     | IDs de bioma, ou `#` seguido de um tipo do BiomeDictionary, como `#OCEAN`.                                                                                                                                                             |
| `infinite.dimensions` | não         | lista de textos           | qualquer dimensão  | Mesmos nomes de `byDimension`. Quando as duas listas são dadas, o lugar precisa atender às duas.                                                                                                                                       |
| `rain`                | não         | objeto                    | nenhum (desligado) | `fluid` precisa ser `minecraft:water`. Transforma a água que flui em fonte enquanto chove sobre ela, como descrito acima. Arquivos de lava a ignoram com um erro, e uma chave desconhecida dentro dela descarta a entrada com um erro. |
| `rain.biomes`         | não         | lista de textos           | qualquer bioma     | Igual a `infinite.biomes`.                                                                                                                                                                                                             |
| `rain.dimensions`     | não         | lista de textos           | qualquer dimensão  | Igual a `infinite.dimensions`.                                                                                                                                                                                                         |
| `rain.chance`         | não         | número inteiro, 1 ou mais | 160                | Uma em cada tantas colunas escolhidas se converte. Quanto menor, mais rápido; 1 converte toda coluna escolhida.                                                                                                                        |
| `rain.maxLevel`       | não         | número inteiro, de 1 a 7  | 4                  | A água que flui do nível 1 até este nível se converte. O nível 1 fica ao lado de uma fonte, e o 7 é a borda mais fina. A água que cai nunca se converte.                                                                               |
| `rain.minHeight`      | não         | número inteiro            | nenhuma            | Menor Y em que o bloco de água pode estar.                                                                                                                                                                                             |
| `rain.maxHeight`      | não         | número inteiro            | nenhuma            | Maior Y em que o bloco de água pode estar.                                                                                                                                                                                             |
| `rain.seaLevel`       | não         | true ou false             | `false`            | `true`: só se converte a água no nível do mar do mundo ou abaixo dele. `false`: a água se converte em qualquer altura.                                                                                                                 |
| `rain.inClaims`       | não         | true ou false             | `true`             | `true`: a água dentro de um claim se converte como qualquer outra. `false`: a água dentro de um claim nunca se converte.                                                                                                               |

### Notas de versão

- **Alcance.** A 1.12.2 aceita um `spread` de até 15. As versões modernas param em 7 e registram um aviso, já que o nível de fluido delas guarda só 8 quantidades.
- **Itens na lava.** Na 1.12.2, um item largado em um fluido de material lava queima e quica com o som de queimadura. Nas versões modernas, não quica.
- **Itens afundando.** Na 1.12.2 e na 26.1.2, um item largado afunda em um fluido quando nenhuma chave está definida. Na 1.20.1, 1.21.1 e 26.2 ele flutua devagar. `buoyancy` deixa todas as versões iguais.
- **Chaves de movimento.** `drag`, `drift` e `buoyancy` são aplicados pelo mod em todas as versões, não pelo código de fluidos do jogo. `push` também, na 1.12.2, e define a corrente do fluido nas versões modernas. Um cliente com outro pacote sofre rubber-banding, como aconteceria com qualquer conteúdo que não bate.
- **Fluidos de lava e movimento.** Na 1.12.2, um fluido de lava move as criaturas com a física da lava, ou como em terra firme quando ele tem uma chave de criatura ou item que substitui a sua queimadura. Nas versões modernas, as criaturas se movem em qualquer fluido que não seja água com a física da água.
- **Visão no fluido.** Com a cabeça em um fluido, um material lava embaça a visão a cerca de um bloco e qualquer outro material a cerca de 20. A sobreposição subaquática aparece quando `drown` está ligado, ou em um material água quando `drown` é omitido.

## Materiais, abas, sons, dicionário de minérios

*blocos e itens*

`<namespace>/materials/*.json`

O caminho do arquivo é o nome do material, que um item de ferramenta ou armadura então cita em `material`.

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

| Chave            | Obrigatória | Valor                       | Padrão                  | O que faz                                                                                                                                                     |
| ---------------- | ----------- | --------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | não         | int, 0 ou mais              | `1`                     | Nível da ferramenta. 0 madeira, 1 pedra, 2 ferro, 3 diamante; níveis mais altos quebram blocos de mods, ou de packs, que exigem mais                          |
| `durability`     | não         | inteiro                     | `250`                   | Usos antes de quebrar                                                                                                                                         |
| `efficiency`     | não         | decimal                     | `6.0`                   | Velocidade de mineração. O diamante é 8                                                                                                                       |
| `damage`         | não         | decimal                     | `2.0`                   | Bônus de dano de ataque                                                                                                                                       |
| `enchantability` | não         | inteiro                     | `14`                    | Qualidade dos encantamentos. O ouro é 22                                                                                                                      |
| `repairItem`     | não         | nome de item, ou `#oreName` | nenhum                  | O que o repara em uma bigorna. Um valor que começa com `#` é um nome do dicionário de minérios, então qualquer item registrado com ele repara (`#netherStar`) |
| `reduction`      | não         | lista de quatro inteiros    |                         | Pontos de armadura, na ordem botas, calças, peitoral, capacete                                                                                                |
| `toughness`      | não         | decimal                     | `0.0`                   | Resistência da armadura, como a do diamante                                                                                                                   |
| `equipSound`     | não         | nome de som                 | `item.armor.equip_iron` | Som ao vestir a armadura                                                                                                                                      |
| `armorTexture`   | não         | prefixo de textura          | o nome do arquivo       | A textura da armadura vestida                                                                                                                                 |
| `requires`       | não         | lista de strings            | nenhum                  | IDs de mods, namespaces de pack ou opções `config:` que precisam estar todas presentes, senão o arquivo é ignorado                                            |

### Abas criativas

*materiais, abas, sons, dicionário de minérios*

`<namespace>/tabs/*.json`

O caminho do arquivo é o nome da aba, a menos que `label` o substitua, e blocos e itens a citam em `creativeTab`.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Chave      | Obrigatória | Valor            | Padrão            | O que faz                                                                                                                |
| ---------- | ----------- | ---------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------ |
| `label`    | não         | texto            | o nome do arquivo | O id da aba: blocos e itens a citam em `creativeTab`, e o nome exibido vem de `itemGroup.<label>` nos arquivos de idioma |
| `icon`     | não         | nome de item     | nenhum            | O item exibido na aba                                                                                                    |
| `requires` | não         | lista de strings | nenhum            | IDs de mods, namespaces de pack ou opções `config:` que precisam estar todas presentes, senão o arquivo é ignorado       |

As abas são lidas uma vez quando o servidor inicia, então uma mudança exige reinício. Nem `/rdpl reload` nem `/rdplserver reload` as lê de novo.

### Sons

*materiais, abas, sons, dicionário de minérios*

`<namespace>/sounds/*.json`

Você escolhe o nome do arquivo, pois só a pasta é lida, e vários arquivos se acumulam.

Um arquivo aqui registra um evento de som com o nome do arquivo, e seu conteúdo não é lido. O áudio vem do `assets/<namespace>/sounds.json` do próprio pacote, no formato do vanilla, então inclua os dois.

Os sons são lidos uma vez quando o servidor inicia, então uma mudança exige reinício. Nem `/rdpl reload` nem `/rdplserver reload` os lê de novo.

### Dicionário de minérios

*materiais, abas, sons, dicionário de minérios*

`<namespace>/oredict/*.json`

Você escolhe o nome do arquivo, pois só a pasta é lida, e vários arquivos se acumulam.

Acrescenta nomes do dicionário de minérios a itens que já existem. Cada chave é um nome do dicionário de minérios e seu valor, os itens registrados sob ele, então um arquivo não tem chaves fixas próprias. Os blocos e itens do próprio pacote citam os seus em `oreDict` na variante.

Uma chave começando com `-` remove em vez de acrescentar: `"-ingotCopper": ["thermalfoundation:material:128"]` tira esse item do nome, e `["*"]` esvazia o nome. As receitas que usavam o nome deixam de combinar com o item imediatamente, que é justamente a intenção. Um nome que nada registra é recusado com um erro, e o mesmo vale para um item que o nome não contém. Uma entrada registrada para todos os metadados, como o vanilla registra `plankWood`, é removida inteira qualquer que seja o metadado citado, e o log avisa; cite-a com `:*` para dizer o mesmo de forma explícita.

**Cópia por padrão.** Um arquivo com uma chave `tag` não lista nomes. Ele acrescenta, a um só nome do dicionário de minérios, todo item cujo nome de registro casa com um padrão, então um pacote pode preencher um nome sem listar cada membro. As outras chaves desse arquivo não são lidas como nomes do dicionário de minérios.

```json
{
  "tag": "logWoodAll",
  "matches": "^minecraft:log2?$",
  "from": "logWood"
}
```

| Chave      | Obrigatória | Valor                          | Padrão | O que faz                                                                                                                                                                                                                                                             |
| ---------- | ----------- | ------------------------------ | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`      | sim         | nome do dicionário de minérios |        | O nome que recebe os itens. Um nome com dois-pontos, como `forge:ingots/copper`, vira o seu nome do dicionário de minérios onde existir um. Do contrário o log diz que não há nome do dicionário de minérios nesta versão e o arquivo é ignorado                      |
| `matches`  | sim         | expressão regular              |        | Um padrão Java testado com busca contra o nome de registro de cada item, escrito `namespace:path`, então casa em qualquer parte do nome a menos que comece com `^` ou termine com `$`. Um arquivo sem padrão, ou com uma expressão inválida, é ignorado e o log avisa |
| `from`     | não         | nome do dicionário de minérios | nenhum | Copia só dos itens já registrados sob este nome, com os metadados que eles trazem ali. Omitido, todo item do jogo é testado e cada casamento entra em `tag` para todo metadado. Um nome `from` sem membros registra um erro no log e não copia nada                   |
| `requires` | não         | lista de strings               | nenhum | IDs de mods, namespaces de pack ou opções `config:` que precisam estar todas presentes, senão o arquivo é ignorado                                                                                                                                                    |

A cópia roda uma vez, depois que todo mod registrou os seus itens e depois que os arquivos simples acima foram aplicados. Um padrão que não casa com nada é registrado no log como aviso e o arquivo não faz nada. `content.oreDictionary` na configuração desliga a pasta inteira.

```json
{
  "_note": "ruby equivalents",
  "gemRuby": ["mypack:ruby", "mypack:polished_ruby:1"],
  "oreRuby": ["mypack:ruby_ore", "minecraft:redstone_ore"]
}
```

| Chave                             | Obrigatória | Valor                   | Padrão | O que faz                                                                      |
| --------------------------------- | ----------- | ----------------------- | ------ | ------------------------------------------------------------------------------ |
| um nome do dicionário de minérios | sim         | lista de nomes de itens |        | Os itens registrados sob ele. Metadados como terceira parte, `"mypack:ruby:1"` |
| um nome começando com `_`         | não         | qualquer coisa          |        | Ignorado, para que um arquivo possa carregar uma nota para si mesmo            |

O dicionário de minérios é lido uma vez quando o servidor inicia, então uma mudança exige reinício. Nem `/rdpl reload` nem `/rdplserver reload` o lê de novo.

## Substituições de propriedades

*blocos e itens*

`<namespace>/overrides/<alvo>/<nome>.json`

O caminho nomeia o alvo: tudo depois de `overrides/` é o namespace e o nome do bloco, item ou tipo de poção que está sendo alterado.

Em todos os outros lugares, um pacote substitui um arquivo ou acrescenta um. Uma substituição não faz nem um nem outro: ela altera as propriedades de um bloco, item ou tipo de poção que já existe, vanilla ou de mod, sem tocar em nenhum de seus arquivos. O caminho nomeia o alvo, então `overrides/minecraft/stone.json` altera `minecraft:stone`, e `overrides/tconstruct/<nome>.json` altera o bloco desse mod do mesmo modo.

Um arquivo de substituição pode usar um seletor no lugar do caminho: `"items": [...]`, `"blocks": [...]` ou `"fluids": [...]`. Com um seletor, o caminho deixa de nomear o alvo e passa a nomear apenas o arquivo. As chaves de item então chegam a todo item selecionado, as de bloco a todo bloco selecionado e as [chaves de fluido](#propriedades-de-fluidos) a todo fluido selecionado. As entradas de item e de bloco usam as formas do seletor de itens: ids, `ns:*`, `ns:id:meta`, `#ore` e `@tab:<nome>`. `effects` continua só com caminho e é ignorado com um erro em um arquivo de seletor. `weight` usa o id de cada item, então também funciona com seletores.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as de que precisa.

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

Toda chave é opcional e um arquivo altera apenas o que cita, então um arquivo em `overrides/minecraft/stone.json` contendo somente `hardness`, `light` e `soundType` faz a pedra ser minerada quase instantaneamente, brilhar e soar como vidro. Um arquivo carrega chaves de bloco, de item e de poção juntas. Estas se aplicam quando o alvo é um bloco:

| Chave           | Valor                          | O que faz                                                                                                                                                                                                                                                                      |
| --------------- | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hardness`      | float                          | Tempo de mineração, o mesmo valor que uma definição de bloco aceita                                                                                                                                                                                                            |
| `resistance`    | float                          | Resistência a explosões                                                                                                                                                                                                                                                        |
| `slipperiness`  | float                          | `0.6` é chão comum, `0.98` é gelo                                                                                                                                                                                                                                              |
| `light`         | `0` a `15`                     | Luz emitida                                                                                                                                                                                                                                                                    |
| `lightOpacity`  | `0` a `255`                    | Quanta luz o bloco detém                                                                                                                                                                                                                                                       |
| `soundType`     | um dos tipos de som            | Sons de passo, de colocação e de quebra                                                                                                                                                                                                                                        |
| `harvestTool`   | classe de ferramenta           | O que o minera; `harvestToolLevel`, padrão `0`, define o nível                                                                                                                                                                                                                 |
| `flammability`  | int                            | Com que facilidade ele queima; `fireSpread`, padrão `5`, com que facilidade o fogo o alcança                                                                                                                                                                                   |
| `blocksSpawns`  | objeto                         | Faz o bloco parar o spawn natural ao redor dele, com os mesmos `radius`, `mobs` e `entities` de um [escudo de spawn](03-blocks-and-items-1.md#escudos-contra-spawn-e-clima) da definição de um bloco. Um escudo que a própria definição do bloco define é substituído por este |
| `blocksWeather` | objeto                         | Faz o bloco segurar chuva e neve ao redor dele, com o mesmo `radius` de um [escudo de clima](03-blocks-and-items-1.md#escudos-contra-spawn-e-clima) da definição de um bloco. Um escudo que a própria definição do bloco define é substituído por este                         |
| `randomTick`    | objeto                         | O bloco vira outro bloco no seu tick aleatório, com os mesmos `becomes`, `chance` e `sound` de um [`randomTick`](03-blocks-and-items-1.md#chaves-de-arquivo) da definição de um bloco. O tick aleatório próprio do bloco, se tiver um, ainda roda primeiro                     |
| `collision`     | `false` ou seis números, 0 a 1 | Substitui onde as entidades batem, escrito como o [`collision`](03-blocks-and-items-1.md#chaves-de-arquivo) de uma definição de bloco. `false` deixa que elas atravessem. Funciona em blocos que montam as próprias caixas, como cercas, escadas e painéis                     |
| `speedFactor`   | número, 0 ou mais              | A cada tick que uma entidade passa no bloco, a velocidade dela é multiplicada por este valor, como o [`speedFactor`](03-blocks-and-items-1.md#chaves-de-arquivo) de uma definição de bloco                                                                                     |
| `jumpFactor`    | número, 0 ou mais              | Multiplica o pulo de um mob ou jogador que pula deste bloco, como o [`jumpFactor`](03-blocks-and-items-1.md#chaves-de-arquivo) de uma definição de bloco                                                                                                                       |
| `creativeTab`   | nome da aba                    | Move o bloco para essa aba                                                                                                                                                                                                                                                     |

### Propriedades de itens

*substituições de propriedades*

E estas quando o alvo é um item:

| Chave            | Valor                                                   | O que faz                                                                                                                                                                                                                                                                                                     |
| ---------------- | ------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxStackSize`   | `1` a `64`                                              | Tamanho da pilha                                                                                                                                                                                                                                                                                              |
| `maxDamage`      | int                                                     | Durabilidade                                                                                                                                                                                                                                                                                                  |
| `containerItem`  | nome de item                                            | Deixado na grade de criação, como acontece com um balde                                                                                                                                                                                                                                                       |
| `food`           | objeto                                                  | Torna o item comestível, veja abaixo                                                                                                                                                                                                                                                                          |
| `weight`         | número a partir de 0                                    | Peso carregado de um item (para um bloco, do seu item), na unidade dos arquivos de pesos. Prevalece sobre cada entrada dos arquivos de pesos. Veja [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                             |
| `fireResistant`  | `true` ou `false`                                       | O item largado não queima no fogo nem na lava. Substitui o valor do item do pacote só para esta chave                                                                                                                                                                                                         |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` ou uma cor do chat | Substitui a `rarity` do item do pacote só para esta chave. Prevalece sobre a `rarity` de cada variante. Um nome desconhecido registra um erro no log e o item fica `common`                                                                                                                                   |
| `rarityWhen`     | lista de objetos                                        | Raridade pelos dados ou metadados da pilha, escrita como as do [arquivo de item](#chaves-de-arquivo-de-itens). Essas entradas são testadas antes das do próprio item do pacote                                                                                                                                |
| `glint`          | `true` ou `false`                                       | Força o brilho de encantamento ligado ou desligado                                                                                                                                                                                                                                                            |
| `full3d`         | `true` ou `false`                                       | Segurado como uma ferramenta (`true`) ou como um item comum (`false`)                                                                                                                                                                                                                                         |
| `enchantability` | int, 0 ou mais                                          | Quão bons são os encantamentos que uma mesa dá a ele, em qualquer item. Ouro é 22                                                                                                                                                                                                                             |
| `creativeTab`    | nome da aba                                             | Move o item para essa aba                                                                                                                                                                                                                                                                                     |
| `harvestLevels`  | objeto de classe de ferramenta para nível               | Define o nível de colheita do item para cada classe de ferramenta que ele nomeia, como `pickaxe`                                                                                                                                                                                                              |
| `attributes`     | objeto                                                  | Substitui o `attributes` do item do pacote só para esta chave. Usa as mesmas formas de um arquivo de item: `{"generic.attackDamage": 4}`, ou a forma longa com `amount`, `operation` (`0` a `2`) e `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` ou `head`). Sem slot, usa-se o slot natural do item |
| `repair`         | `false`, ou um id de item, `ns:id:meta`, `#ore` ou `*`  | Substitui o `repair` do item do pacote só para esta chave. `false` recusa o reparo na bigorna. `true` ou uma string vazia registra um erro no log e deixa o reparo como está                                                                                                                                  |

Um nome que é ao mesmo tempo bloco e item, e o item de todo bloco colocável é, aceita os dois grupos em um só arquivo:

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

Em `overrides/minecraft/planks.json` isso faz as tábuas quebrarem quase tão rápido quanto terra e permite comê-las. `food` aceita `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` permite comer com a barra de fome cheia) e `effects`, cujas entradas são escritas exatamente como as de um tipo de poção. Um item que já é comida recebe novos `heal`, `saturation` e `alwaysEdible`; `effects` em um deles não é aceito, e o log avisa. Quando o item comestível coloca um bloco, mire no céu para comer, já que mirar em um bloco o coloca: essa é a ordem de uso do vanilla, não um bug.

### Propriedades de fluidos

*substituições de propriedades*

Um arquivo com uma lista `fluids` altera fluidos que já existem. A lista traz nomes de fluidos, ou `*` para todos os fluidos, e estas chaves valem só em tal arquivo:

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

| Chave             | Valor                                  | O que faz                                                                   |
| ----------------- | -------------------------------------- | --------------------------------------------------------------------------- |
| `temperature`     | int, kelvin                            | A temperatura do fluido                                                     |
| `density`         | int                                    | Negativo faz o fluido flutuar para cima                                     |
| `viscosity`       | int                                    | Quão devagar ele flui                                                       |
| `luminosity`      | `0` a `15`                             | Luz emitida                                                                 |
| `gaseous`         | `true` ou `false`                      | Se é tratado como gás                                                       |
| `color`           | cor hex                                | Tonalidade do fluido                                                        |
| `rarity`          | `common`, `uncommon`, `rare` ou `epic` | A raridade do fluido                                                        |
| `unlocalizedName` | texto                                  | O nome pelo qual o fluido é exibido, lido da chave de idioma `fluid.<text>` |

### Efeitos de tipos de poção

*substituições de propriedades*

`effects` no nível superior do arquivo reescreve de uma vez a lista de efeitos de um tipo de poção:

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

Em `overrides/minecraft/swiftness.json`, a Poção de Agilidade agora concede Levitação. Cada entrada aceita `potion` (obrigatório), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) e `showParticles` (`true`), igual ao que vale em `potion_types/`, e a lista não pode ser vazia.

### Outros mods, recarregamentos e limites

*substituições de propriedades*

Um alvo que pertence a outro mod deve levar esse mod em `requires`, para que o arquivo seja ignorado silenciosamente quando o mod não está instalado, em vez de ser reportado como alvo ausente:

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

As substituições valem em tempo real. Os valores originais são lembrados antes da primeira alteração, então desativar o pacote e executar `/rdpl reload` devolve tudo ao que era, sem reiniciar; o mesmo acontece a cada entrada em um mundo. Um arquivo por alvo: quando dois pacotes substituem a mesma coisa, o arquivo do pacote posterior substitui o anterior por inteiro, e o log avisa.

Isso inclui `randomTick`: uma regra adicionada ou removida por um recarregamento vale na hora, tanto em chunks já carregados quanto nos novos.

Dois limites que vale conhecer. Um bloco ou item cujo próprio código calcula uma propriedade ignora o campo por trás dela, então a substituição se aplica mas não muda nada; o vanilla só faz isso com a resistência a explosões das escadas, mas os mods são livres para fazê-lo em qualquer lugar. E itens tornados comestíveis só funcionam em itens sem comportamento próprio de clique direito: um item que já faz algo quando usado continua fazendo isso.

As substituições exigem o pacote tanto no cliente quanto no servidor, já que a velocidade de mineração, a luz e o ato de comer acontecem todos na tela do jogador, então não servem para pacotes do lado do servidor. `overrides` na categoria de config `content` desativa a pasta por completo.

**O que o `/rdplserver reload` recarrega.** Estas pastas são lidas de novo em um mundo em execução: `anvils`, `affixes`, `enchanting`, `sleeping`, `hardness` (os grupos, não a passagem do gerador de mundo que troca blocos), `raids`, `ranks`, `fluids` (as regras de fluido vanilla), `orders`, `disabled` (quais itens e blocos ficam ocultos ou bloqueados, não receitas já removidas), `dungeons`, `dungeonthemes`, `structuremaps`, `exposures`, `gates`, `intro`, `weights` e os drops de mobs. Um handler cuja condição só fica verdadeira por uma mudança de pack é registrado ao fim do reload. Esvaziar `weights` limpa a exibição de peso em todos os clientes de uma vez.

**O que ainda exige reinício.** `materials`, `tabs`, `sounds`, `oredict`, os arquivos de blocos e itens de contêiner, portway e upgrade, `entities` (variantes de entidade), os dados dos portões de troca, as trocas de bloco de dureza na geração de mundo, receitas que arquivos disabled já removeram e o gerador populado, tudo em `worldgen`, e os arquivos `celestial`, `dimensions` e de estação. Mudar um desses e recarregar não faz nada até o servidor iniciar de novo.

## Grupos de dureza

*blocos e itens*

`<namespace>/hardness/*.json`

O caminho do arquivo nomeia o grupo no log e nada mais o lê, então vários arquivos se acumulam.

Dá a um grupo de blocos um multiplicador de tempo de mineração, sorteado por posição de bloco. O bloco em si nunca é alterado: nada é registrado, nada é escrito no mundo, e um mundo aberto sem o pacote é vanilla comum.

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

| Chave             | Obrigatória | Valor                                         | Padrão      | O que faz                                                                                                                                                                                                                                                                 |
| ----------------- | ----------- | --------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | sim         | lista de nomes de blocos ou objetos           |             | O grupo. As mesmas três formas de um `replace` do worldgen                                                                                                                                                                                                                |
| `except`          | não         | lista de nomes de blocos ou objetos           | nenhum      | Retirados do grupo, seja o que `blocks` disser                                                                                                                                                                                                                            |
| `miningTime`      | não         | número, ou objeto com `min` e `max`           | `1.0`       | Quantas vezes mais tempo o bloco leva para quebrar, tanto para um jogador quanto para um mob com `digs`                                                                                                                                                                   |
| `blastResistance` | não         | número, ou objeto com `min` e `max`           | `1.0`       | Multiplica a resistência a explosões do bloco                                                                                                                                                                                                                             |
| `buckets`         | não         | 1 a 256                                       | `10`        | Em quantos degraus o intervalo é dividido                                                                                                                                                                                                                                 |
| `minHeight`       | não         | int                                           | `0`         | Abaixo disto o sorteio é o degrau mais duro                                                                                                                                                                                                                               |
| `maxHeight`       | não         | int                                           | `255`       | Acima disto o sorteio é o degrau mais duro                                                                                                                                                                                                                                |
| `unbreakable`     | não         | booleano                                      | `false`     | `true`: nenhum jogador em sobrevivência ou aventura e nenhum mob `digs` pode quebrar os blocos do grupo, qualquer que seja o `miningTime`. O criativo ainda os quebra, e explosões ainda seguem `blastResistance`. `false`: eles quebram no ritmo que `miningTime` define |
| `field`           | não         | objeto                                        | veja abaixo | A forma em que o sorteio se agrupa                                                                                                                                                                                                                                        |
| `requires`        | não         | lista de ids de mods ou namespaces de pacotes | nenhum      | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                  |

Um único número dá a todo bloco do grupo o mesmo multiplicador, e nada é sorteado. Um `min` e um `max` sorteiam por posição: `max` onde o campo está vazio, `min` no meio de um aglomerado, e os degraus entre eles decididos por `buckets`.

### Mineração de aventura e desbloqueios

*grupos de dureza*

| Chave         | Obrigatória | Valor               | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------- | ----------- | ------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | não         | booleano            | `false` | `true`: o bloco permanece onde está quando é minerado: os drops, a experiência, o desgaste da ferramenta e o som de quebra acontecem, e o bloco continua ali para ser minerado de novo, então o grupo é um veio sem fim no ritmo que `miningTime` definir. O modo criativo o remove como sempre. `false`: o bloco é removido quando é minerado, como de costume                                                                                                                  |
| `adventure`   | não         | objeto              | nenhum  | Quem pode quebrar o grupo no modo aventura, onde nada quebra de outra forma. `tools` lista os itens dos quais um deve estar na mão, vazio para qualquer coisa segurada; `teams`, `players` e `entities` dizem quem, uma equipe pelo nome, um jogador pelo nome, um mob pelo id de entidade para a tarefa `digs`, e os três vazios significam qualquer um com a ferramenta. Sobrevivência e criativo não são afetados                                                             |
| `advancement` | não         | `namespace:caminho` | nenhum  | O grupo só vale para um jogador depois que ele tiver esse avanço. Dois grupos podem citar o mesmo bloco, um com avanço e outro sem, e o desbloqueado vence; um jogador sem ele recebe o grupo simples, ou o vanilla se não houver. Mobs não têm avanços, então um grupo restrito nunca chega a uma tarefa `digs`, e a resistência a explosões e o sorteio de textura, que não pertencem a nenhum jogador, vêm do grupo simples                                                   |
| `becomes`     | não         | objeto              | nenhum  | Os blocos do grupo se transformam em outro bloco, no mundo todo, no momento em que qualquer jogador obtém o avanço `advancement`: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Todo chunk carregado é varrido de uma vez, um chunk carregado depois é varrido ao entrar, e um chunk criado depois é varrido logo após seu minério ser colocado, então o bloco antigo some para sempre. Dê ao novo bloco um grupo próprio para mudar como ele é minerado |

### Quem e onde

*grupos de dureza*

| Chave                                                                                                   | Obrigatório | Valor                             | Padrão   | O que faz                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------- | ----------- | --------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como em um bloqueio de receita    | nenhum   | A posição que um jogador precisa ter para o grupo contar para ele, verificada como em um bloqueio de receita e junto com `advancement` quando os dois são definidos. Mobs não têm posição, então esse grupo nunca alcança uma tarefa `digs`                                                                                |
| `dimensions`                                                                                            | não         | lista de ids ou nomes de dimensão | qualquer | O grupo só conta nestas dimensões, ou em todas menos elas quando `dimensionsAreBlacklist` for `true`. Mesmos nomes do `byDimension` de um fluido, e ids numéricos também funcionam. A velocidade de mineração, a resistência a explosões e a rolagem de textura seguem isso, e fora delas `becomes` deixa os blocos em paz |
| `dimensionsAreBlacklist`                                                                                | não         | booleano                          | `false`  | `true`: `dimensions` nomeia as dimensões a evitar. `false`: nomeia as únicas a usar                                                                                                                                                                                                                                        |
| `environments`                                                                                          | não         | lista de nomes de ambiente        | qualquer | O grupo só conta onde um destes ambientes está ativo no bloco. Quando `dimensions` também é definido, os dois precisam bater. A velocidade de mineração, a resistência a explosões e a rolagem de textura seguem isso                                                                                                      |

A resistência a explosões e a rolagem de textura não pertencem a jogador nenhum, então um grupo com posição nunca as concede.

### O campo

*grupos de dureza*

O sorteio não é feito para cada bloco inteiramente por conta própria, ou duro e macio seriam pura estática, sem forma alguma. `field` decide que forma ele toma, e `type` escolhe entre duas maneiras de chegar lá.

```json
{
  "field": { "type": "speckle" }
}
```

| Chave  | Obrigatória | Valor                 | Padrão    | O que faz                    |
| ------ | ----------- | --------------------- | --------- | ---------------------------- |
| `type` | não         | `speckle` ou `seeded` | `speckle` | Qual das duas abaixo é usada |

#### speckle

*o campo*

Cada bloco sorteia seu próprio degrau, e um bloco a uma face de distância pode passar a ele um degrau mais fraco. Isso dá manchas densas e de grão fino, a maioria de um único bloco, com um ou outro trecho maior onde elas se encontram. Das duas, é a que mais se aproxima da sensação de mineração do mod de onde isto foi emprestado.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| Chave     | Obrigatória | Valor                  | Padrão                                 | O que faz                                                                                                     |
| --------- | ----------- | ---------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `chances` | não         | lista de ints, por mil | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | Com que frequência um bloco começa em cada degrau, o mais macio por último. O que sobrar é o degrau mais duro |
| `spread`  | não         | 0.0 a 1.0              | `0.15`                                 | Com que frequência um degrau passa ao bloco vizinho, um degrau mais fraco ou três                             |

A lista é lida com o mais macio por último, então a entrada final é o degrau mais macio e a primeira é um acima do mais duro. Os números acima somam 190 por mil, então cerca de oito blocos em cada dez não sorteiam degrau próprio e começam no degrau mais duro. `spread` sobe alguns deles, e por isso pouco mais de sete em cada dez ficam no degrau mais duro e o resto se espalha pelos degraus mais macios.

#### seeded

*o campo*

As sementes ficam em uma malha calculada a partir do mundo e da posição, e o degrau de um bloco vem da proximidade da semente mais próxima. Isso dá trechos menos numerosos, maiores e mais arredondados que se fundem uns nos outros, e pode fazer crescer braços.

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

| Chave      | Obrigatória | Valor         | Padrão | O que faz                                  |
| ---------- | ----------- | ------------- | ------ | ------------------------------------------ |
| `cell`     | não         | int, blocos   | `8`    | A distância entre as sementes              |
| `seeds`    | não         | 1 a 4         | `1`    | Sementes em cada célula                    |
| `reach`    | não         | float, blocos | `3.0`  | Até onde chega a influência de uma semente |
| `arms`     | não         | 0 a 6         | `0`    | Braços que irradiam de cada semente        |
| `armReach` | não         | float, blocos | `0.0`  | Até onde chegam os braços                  |

Com `arms` omitido, os trechos são redondos. Dar braços a uma semente a transforma em um nó com tentáculos, e os braços de nós vizinhos se estendem uns para os outros, o que é um veio e não uma bolha. Mantenha `reach` acima da metade de `cell`, ou os trechos não conseguem se tocar e você obtém bolas separadas sem nada entre elas.

### Exibindo

*grupos de dureza*

O multiplicador é invisível por si só. Para que um jogador veja quais blocos são resistentes, dê ao bloco um blockstate com uma variante por bucket, todas de peso igual, listadas com a mais dura primeiro:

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

O Minecraft já escolhe uma variante a partir da posição de um bloco, e um grupo de dureza lhe entrega o bucket em vez disso, então a textura e o multiplicador sempre concordam.

Três coisas precisam estar certas, e nenhuma delas se anuncia quando está errada.

**Exatamente `buckets` entradas, todas com o mesmo peso.** O bucket é usado como uma posição na lista, então uma lista de tamanho diferente, ou uma em que os pesos diferem, aponta silenciosamente para a textura errada.

**Um nome de modelo sem `block/` na frente.** Um blockstate acrescenta `block/` sozinho, então `"model": "mypack:step_stone"` lê o arquivo em `models/block/step_stone.json`. Escrever `mypack:block/step_stone` procura `models/block/block/step_stone.json`, que não existe, e a entrada é descartada sem uma palavra.

**A mesma chave que o jogo pede.** Nem todo bloco é indexado como suas propriedades sugerem. A pedra vanilla indexa tudo sob `normal`, não `variant=stone`, então uma substituição que só escreve `variant=stone` é mesclada e depois nunca consultada. Escrever as duas chaves é seguro, já que a mesclagem é por chave e um pacote prevalece sobre o que veio antes.

Defina `worldgenDebug` como `true` e todo grupo de dureza é verificado contra seu modelo processado ao entrar em um mundo, nomeando o blockstate, quantas variantes sobreviveram, que textura cada uma acabou recebendo e quais pacotes o jogo mesclou para chegar lá. Essa é a forma mais rápida de achar qualquer um dos três problemas acima, e também avisa quando substituir um blockstate compartilhado alterou um estado que o grupo nunca citou.

### O que não alcança

*grupos de dureza*

Somente a mineração do próprio jogador é alterada. Máquinas que quebram blocos leem a dureza do bloco diretamente e não são afetadas. Blocos que um jogador coloca são sorteados como quaisquer outros, já que o sorteio pertence ao lugar e não ao bloco, e um bloco levado para outro lugar assume o que seu novo lugar disser.

## Sementes de grama

*blocos e itens*

`<namespace>/grass_seeds/*.json`

O nome do arquivo no caminho aparece só no log e nada mais o lê, então vários arquivos se acumulam.

Altera as sementes que quebrar grama alta pode dropar. Um pacote acrescenta a própria semente à lista ou tira uma semente do vanilla dela.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Chave          | Tipo                 | Padrão | O que faz                                                                                                                                                       |
| -------------- | -------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | lista                | nenhum | Sementes a acrescentar. Cada entrada é um objeto com as chaves abaixo.                                                                                          |
| `add[].item`   | id de item           | nenhum | A semente, como `namespace:name` ou `namespace:name:meta`. Um item desconhecido registra uma linha no log com o nome do arquivo e o id, e a entrada é ignorada. |
| `add[].weight` | número               | `10`   | Quão provável é a semente em relação às outras da lista. As sementes de trigo do vanilla pesam 10. Nunca abaixo de 1.                                           |
| `remove`       | lista de ids de item | nenhum | Sementes a tirar da lista, inclusive as do vanilla. Um `remove` que não casa com nenhuma entrada registra que não casou com nada.                               |
| `requires`     | lista                | nenhum | Ids de pacote que precisam estar todos carregados para o arquivo valer.                                                                                         |

Primeiro rodam as remoções de todos os arquivos, depois todas as adições, então uma semente removida em um arquivo e acrescentada em outro fica presente. A lista volta à do jogo antes de cada recarregamento, então tirar um pacote devolve as sementes de trigo.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](03-blocks-and-items-1.md) · [Próximo →](04-crafting-loot-and-trade.md)
