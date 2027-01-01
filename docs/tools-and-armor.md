# tools, weapons and armor

```java
import daggry.api.*;

@Mod("gems")
class Gems {
    void load(Game game) {
        Item ruby = game.item("ruby");

        Item sword = game.item("ruby_sword")
            .like("diamond_sword")
            .durability(2000)
            .damage(8)
            .repairWith(ruby);

        game.craft(sword).shape("r", "r", "s").with('r', ruby).with('s', "stick");
    }
}
```

`like` makes it a sword. it sweeps, takes sword enchantments and has the numbers of a diamond one. everything else changes one of those numbers, in any order.

[like](items.md#like) also works for `bow` and `shears`.

## numbers

| method | what it does | needs |
|-|-|-|
| `durability(2000)` | how many uses until it breaks. `0` never breaks | |
| `repairWith(ruby)` | what repairs it in an anvil, a quarter at a time | durability of 4 or more |
| `damage(8)` | attack damage, the number in the tooltip | |
| `attackSpeed(1.6)` | hits a second at full strength, also in the tooltip | |
| `miningSpeed(9)` | how fast it mines the blocks it's made for | like a pickaxe, axe, shovel or hoe |
| `armor(4)` | how much it protects, the number in the tooltip | like armor |
| `wornTexture("file.png")` | the picture on the body | like armor |
| `enchanting(15)` | higher gives better enchantments at the table | like a tool, weapon or armor |

what you leave out stays like the one you copied. minecraft's own, to compare:

| | durability | mining speed | sword damage | enchanting |
|-|-|-|-|-|
| wood | 59 | 2 | 4 | 15 |
| stone | 131 | 4 | 5 | 5 |
| iron | 250 | 6 | 6 | 14 |
| gold | 32 | 12 | 4 | 22 |
| diamond | 1561 | 8 | 7 | 10 |
| netherite | 2031 | 9 | 8 | 15 |

an empty hand does 1 damage, 4 times a second. swords have attack speed 1.6.

## what a pickaxe can mine

that comes from `like`. `like("iron_pickaxe")` can't get obsidian, no matter how fast it is. for that use `like("diamond_pickaxe")` and make it slower.

`like("netherite_sword")` and everything else from netherite doesn't burn in lava. for other things there's [fireproof](items.md#settings).

## without like

```java
game.item("club").damage(6).attackSpeed(1).durability(100);
```

a thing that hits hard. it loses one use per hit, can't sweep and only takes enchantments like unbreaking.

## when it hits

```java
Item scythe = game.item("scythe").like("iron_hoe").damage(7).attackSpeed(1);

scythe.onHit(e -> {
    if (e.target() instanceof Mob mob && mob.is("zombie")) e.damage(e.damage() * 2);
    e.player().heal(2);
});
```

`onHit` works on every item. it runs right before the damage, for mobs and for other players.

| | |
|-|-|
| `e.player()` | who hit |
| `e.target()` | who gets hit, a mob or a player |
| `e.damage()`, `e.damage(10)` | the damage before armor, and changing it |
| `e.cancel()` | no damage |

- a sweep runs it for everyone it reaches
- for a bow it runs when the arrow hits. that's how you make one stronger, `damage` doesn't change arrows
- it runs before [onMobHit and onPlayerHurt](events.md#damage)
- it doesn't run for damage your code does with `hurt`

## armor

```java
game.item("ruby_helmet").like("diamond_helmet").armor(4).wornTexture("ruby_armor.png");
game.item("ruby_leggings").like("diamond_leggings").armor(7).wornTexture("ruby_armor_legs.png");
```

the end of the name you copy decides where it goes: `_helmet`, `_chestplate`, `_leggings` or `_boots`.

| armor | helmet | chestplate | leggings | boots |
|-|-|-|-|-|
| iron | 2 | 6 | 5 | 2 |
| diamond | 3 | 8 | 6 | 3 |

20 is a full bar.

it has two pictures. `ruby_helmet.png` is the item, like always. `wornTexture` is the one on the body, 64x32. leave it out and it looks like the one you copied.

one file works for helmet, chestplate and boots. leggings need their own. the easiest way is to paint over minecraft's. open the game's `.jar` in the `versions` folder like a zip, they're in `assets/minecraft/textures`:

| version | helmet, chestplate, boots | leggings |
|-|-|-|
| 26.4.1 | `entity/equipment/humanoid/diamond.png` | `entity/equipment/humanoid_leggings/diamond.png` |
| 1.21.1 and 1.20.1 | `models/armor/diamond_layer_1.png` | `models/armor/diamond_layer_2.png` |

on 26.4.1 baby zombies wear the one you copied, their picture has another shape.

## a bonus for the whole set

```java
Item helmet = game.item("ruby_helmet").like("diamond_helmet");
Item boots = game.item("ruby_boots").like("diamond_boots");

game.every(1, () -> {
    for (Player player : game.players()) {
        if (player.wearing(helmet) && player.wearing(boots)) player.effect("fire_resistance", 2);
    }
});
```

`wearing` takes a name or the item itself.

## a whole set

nine items are a lot of the same lines. write them once:

```java
import daggry.api.*;

@Mod("gems")
class Gems {
    Game game;
    Item ruby;

    void load(Game game) {
        this.game = game;
        ruby = game.item("ruby");

        tool("sword", "r", "r", "s");
        tool("pickaxe", "rrr", " s ", " s ").miningSpeed(10);
        tool("axe", "rr", "rs", " s").miningSpeed(10);
    }

    Item tool(String kind, String... shape) {
        Item tool = game.item("ruby_" + kind).like("diamond_" + kind).durability(2000).repairWith(ruby);
        game.craft(tool).shape(shape).with('r', ruby).with('s', "stick");
        return tool;
    }
}
```

[RubyGear.java](../examples/RubyGear.java) has all nine.

## mining more than one block

```java
Item hammer = game.item("hammer").like("iron_pickaxe").durability(1500);

game.onBlockBreak(e -> {
    Player player = e.player();
    Place above = e.place().move(0, 1, 0);
    if (player.holding().is(hammer) && player.world().block(above).is(e.block())) player.mine(above);
});
```

`player.mine` mines a block as if the player did it: with what's in their hand, its drops, its enchantments and one use less. it's `false` if that didn't work, for example with bedrock. your own `onBlockBreak` doesn't run again for these.

[Smasher.java](../examples/Smasher.java) has a hammer that mines 3x3.

## pictures for a bow

`ruby_bow.png` is the normal one. `ruby_bow_pulling_0.png`, `ruby_bow_pulling_1.png` and `ruby_bow_pulling_2.png` are for pulling it. if they're missing it keeps the normal one.
