# items

```java
import daggry.api.*;

@Mod("gems")
class Gems {
    void load(Game game) {
        Item ruby = game.item("ruby").name("Ruby").stackSize(16);

        ruby.onUse(e -> {
            e.useUp();
            e.player().give("emerald", 3);
        });
    }
}
```

put a picture at `mods/gems/ruby.png` and it's done. the item shows up in the creative menu under ingredients, in search, and as `/give @s gems:ruby`.

## the id

`game.item("ruby")` in the mod `gems` makes `gems:ruby`. the part you write can only use `a-z`, `0-9` and `_`. an item and a block in the same mod can't share a name.

when you use an item somewhere else you have three options:

| you write | you get |
|-|-|
| `"emerald"` | minecraft's emerald, no prefix needed |
| `"gems:ruby"` | the item from the mod `gems` |
| the variable, `ruby` | the same item, and java catches typos |

`"ruby"` on its own means `minecraft:ruby`, which doesn't exist. for your own items use the variable.

## settings

| method | what it does | if you leave it out |
|-|-|-|
| `name("Ruby")` | the name players see | made from the id, `fire_ruby` turns into `Fire Ruby` |
| `stackSize(16)` | how many fit in a slot, 1 to 99 | 64 |
| `texture("red.png")` | which picture to use | `<item>.png` |

they all give the item back, so you can chain them.

## pictures

pictures are `.png` files in `mods/<mod id>/`. minecraft's own are 16x16. see-through parts work. folders work too:

```java
game.item("sapphire").texture("gems/blue.png");
```

no picture means the purple and black squares, and a line in the log with the exact path it looked for. save a new picture while the game runs and it shows up by itself.

## right click

`onUse` runs when a player right clicks with the item in either hand.

```java
Item bread = game.item("magic_bread");

bread.onUse(e -> {
    e.useUp();
    e.player().give("bread", 5);
    e.player().tell("it multiplied");
});
```

| | |
|-|-|
| `e.player()` | who used it, see [players](players-and-saving.md) |
| `e.useUp()` | takes one away |
| `e.useUp(3)` | takes three away |

nothing gets used up in creative, same as normal minecraft. if the player is looking at something with its own right click, like a chest, the chest wins.

## next

[recipes](recipes.md) to make it craftable, [events](events.md) to drop it from something.
