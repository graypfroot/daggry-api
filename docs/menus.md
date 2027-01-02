# menus, chests and windows

```java
import daggry.api.*;

@Mod("shop")
class Shop {
    void load(Game game) {
        Menu shop = game.menu("Shop");

        shop.button("bread", "4 bread\n1 emerald", e -> {
            if (e.player().take("emerald")) e.player().give("bread", 4);
            else e.player().sound("entity.villager.no");
        });

        game.command("shop", e -> e.player().open(shop));
    }
}
```

type `/shop` and click the bread. it costs an emerald from your inventory, without one a villager says no.

a menu looks like a chest, and every button is an item with a text and code that runs when someone clicks it. the first line of the text is the name, `\n` starts a new line.

call `button` again for more of them. the menu gets as many rows as it needs, and from 55 buttons on it has pages with arrows at the bottom.

players need nothing for it, normal minecraft is enough.

a whole shop is the same lines over and over, so write them once:

```java
import daggry.api.*;

@Mod("big-shop")
class BigShop {
    void load(Game game) {
        Menu shop = game.menu("Shop");
        sell(shop, "bread", 4, 1);
        sell(shop, "golden_apple", 1, 5);
        sell(shop, "ender_pearl", 1, 3);

        game.command("bigshop", e -> e.player().open(shop));
    }

    void sell(Menu shop, String item, int count, int price) {
        shop.button(item, count + "x\n" + price + " emeralds", e -> {
            if (e.player().take("emerald", price)) e.player().give(item, count);
            else e.player().sound("entity.villager.no");
        });
    }
}
```

## clicks

| | |
|-|-|
| `e.player()` | who clicked |
| `e.right()` | if it was a right click |
| `e.shift()` | if they held shift |
| `e.slots()` | what's in the [slots](#a-block-with-slots) of this menu |

the menu stays open. `e.player().close()` closes it, `e.player().open(other)` goes to another one.

**nobody can see a `hint` or a `title` while a menu is open**, the menu is in front of them. play a sound like the shop does, or close the menu first. the chat can still be read, so `tell` works too.

you can make menus whenever you want, also a new one for every player. this one has all the places from the [warp commands](commands.md#commands-with-parts):

```java
game.command("warps", e -> {
    Menu warps = game.menu("Warps");
    for (String name : game.data().names()) {
        Place to = game.data().place(name, null);
        warps.button("ender_pearl", name, c -> c.player().teleport(to));
    }
    e.player().open(warps);
});
```

## putting things where you want

draw it, like a [recipe](recipes.md#with-a-shape):

```java
Menu start = game.menu("Start",
    "         ",
    "  s   h  ",
    "        x");

start.button('s', "compass", "Spawn", e -> e.player().teleport(new Place("overworld", 0.5, 100, 0.5)));
start.button('h', "book", "Help\nwhat to do here", e -> e.player().tell("just dig"));
start.button('x', "barrier", "Close", e -> e.player().close());
```

- 1 to 6 rows with 9 letters. 1 row with 5 looks like a hopper, 3 rows with 3 like a dispenser
- a space stays empty. one letter can be in several places
- next to real [slots](#a-block-with-slots) an empty place looks like a slot too. draw a dot there and add `.item('.', "gray_stained_glass_pane", "")`
- every letter needs a `button`, `item` or `slot`
- `start.item('s', "book", "text")` is a picture that does nothing

the three numbers are a place in your world, f3 shows where you are. take one with ground under it, 100 is high up.

[Shop.java](../examples/Shop.java) has both kinds: a drawn start page that opens lists with pages. a shift click in there sells all you have.

## a block with slots

```java
game.block("crate").like("oak_planks").slots(27);
```

that's a chest. a right click opens it, everyone sees the same things in it, hoppers and comparators work, and everything drops when it's gone. it can have 1 to 54 slots. like with a chest, sneak to place something against it.

for a machine, draw the menu with slots:

```java
Menu inside = game.menu("Grinder", "i > o")
    .slot('i', "cobblestone", "gravel")
    .item('>', "arrow", "")
    .output('o');

CustomBlock grinder = game.block("grinder").like("furnace").slots(inside);

grinder.every(1, e -> {
    Slots in = e.block().slots().at('i'), out = e.block().slots().at('o');
    if (in.item().is("cobblestone") && out.give("gravel")) in.take("cobblestone");
    else if (in.item().is("gravel") && out.give("sand")) in.take("gravel");
});
```

| | |
|-|-|
| `slot('i')` | players and hoppers can put anything in |
| `slot('i', "cobblestone", "#coals")` | only these. `#` is a [group](recipes.md#any-kind-of-planks) |
| `output('o')` | can only be taken out |

hoppers take from every slot. if there's an `output`, only from that.

`e.block().slots()` is what's in there, [Slots](#slots). it's saved with the world and moves along when a piston pushes the block. in `onRemove` it's still there, and what you leave in it drops.

things stay with their letter. so you can add slots or move them around while machines are full, everything is still where it belongs. if you rename a letter, its things stay at that place. what has no place anymore is kept and comes out when the block is broken.

`onUse` still works on such a block and runs before it opens. if it opens another menu or a [window](#windows), the slots stay closed. that makes a lock with a code:

```java
CustomBlock safe = game.block("code_safe").like("iron_block").slots(27);

safe.onUse(e -> e.player().ask("what's the code?", code -> {
    if (code.equals("1234")) e.player().open("Safe", e.block().slots());
    else e.player().hint("wrong");
}));
```

to keep somebody out completely, cancel [onBlockClick](events.md#clicks). hoppers still get in, and everything drops when someone breaks it.

a button gets the slots next to it with `e.slots()`:

```java
Menu bin = game.menu("Trash can", "sssssssss", "        x")
    .slot('s')
    .button('x', "lava_bucket", "Burn it all", e -> e.slots().clear());

game.block("trash_can").like("iron_block").slots(bin);
```

## a backpack

```java
Item backpack = game.item("backpack").stackSize(1);

backpack.onUse(e -> e.player().open("Backpack", e.player().slots("backpack", 27)));
```

`player.slots("backpack", 27)` belongs to one player in one world. `game.slots("bank", 54)` belongs to the whole world. the name is only for you. use the same number everywhere you write it.

these slots have no letters, they only grow at the end. make the number bigger whenever you want, but in a menu you drew for them, new slots go behind the old ones.

it's the player's backpack and not the item's. a second one opens the same slots.

it also works with a menu you drew, when that has as many slots:

```java
Menu sell = game.menu("Sell gold", "ssssssss$")
    .slot('s', "gold_ingot")
    .button('$', "emerald", "Sell\n1 emerald each", e -> {
        int gold = e.slots().count();
        e.slots().clear();
        if (gold > 0) e.player().give("emerald", gold);
    });

game.command("sell", e -> e.player().open(sell, e.player().slots("sell", 8)));
```

what people leave in there is still there next time. `e.player().slots(...)` doesn't know the letters of a menu, there it's `at(0)`.

[Storage.java](../examples/Storage.java) has a crate, a backpack and a machine that dries rotten flesh into leather.

## Slots

| | |
|-|-|
| `at('i')` | only the ones with that letter |
| `at(0)` | only the first one |
| `item()` | the first thing in there, `air` if it's empty |
| `count()`, `count("gravel")` | how many things, or how many of one |
| `give("gravel", 2)` | puts it in. `false` if it doesn't fit, then nothing changes |
| `take("gravel", 2)` | takes it out. `false` if there isn't enough, then nothing changes |
| `clear()` | everything is gone |
| `size()` | how many slots |

your code can put things into every slot, also into an `output`.

if you take slots away later, or the mod of an item is missing, what has no place anymore stays saved and comes back when there's a place again. if the mod of the block is missing, its things [hang in the air](troubleshooting.md#some-mods-this-world-uses-are-missing) where it was.

## windows

for text, numbers and things to choose from:

```java
Window hero = game.window("Your hero")
    .input("name", "")
    .choice("class", "warrior", "mage", "archer")
    .button("Start", e -> e.player().tell("welcome " + e.text("name") + " the " + e.text("class")));

game.command("hero", e -> e.player().open(hero));
```

| | | read it with |
|-|-|-|
| `text("hi")` | some text | |
| `item("diamond", "hi")` | an item with text next to it | |
| `input("name", "Steve")` | a text field and what's in it at the start, 256 letters at most | `e.text("name")` |
| `number("age", 1, 100, 20)` | a slider from 1 to 100 that starts at 20, whole numbers only | `e.number("age")` |
| `yes("show hints", true)` | a switch | `e.yes("show hints")` |
| `choice("class", "warrior", "mage")` | one of these. the first one is chosen at the start | `e.text("class")` |
| `button("Start", run)` | closes the window and runs your code | |

- the name is also what players see, `show hints` turns into `Show hints`
- text comes first, then the things to fill in, then the buttons, no matter how you write them
- there's always one more button to cancel or go back. that one and escape run nothing
- with something to fill in it needs a `button`. with only text it doesn't
- 50 things to fill in at most
- a window in front of a menu closes together with it, like when the block gets broken. dying, changing worlds and a reload close it too. nothing runs then, and what was typed is gone
- the second number of a slider can't be smaller than the first. so for `number("coins", 1, coins, 1)` check first if they have one
- a `choice` needs at least one thing in it. if it's a list, like who's online, check first if that's empty
- people can leave a text field empty or write nonsense, so check it

for a number that somebody types:

```java
game.command("pay", e -> e.player().open(game.window("Pay")
    .input("coins", "")
    .button("Pay", w -> {
        String typed = w.text("coins").strip();
        if (!typed.matches("[0-9]{1,6}")) {
            w.player().tell("that's not a number");
            return;
        }
        int coins = Integer.parseInt(typed);
        w.player().tell("you paid " + coins);
    })));
```

`[0-9]{1,6}` means one to six digits. up to nine fit in an `int`.

to start a `choice` with something that isn't first, name it twice: `choice("color", now, "blue", "red", "green")`.

one question is shorter:

```java
game.command("petname", e -> {
    Mob pet = e.player().look(5).mob();
    if (pet != null) e.player().ask("What's its name?", name -> pet.name(name));
});
```

on 26.4.1 everyone can see windows. on 1.21.1 and 1.20.1 players need [dagbric](https://github.com/graypfroot/dagbric). `open` and `ask` are `false` for the others, so have a command for them too.

on 26.4.1 a slider has 192 steps. with more numbers than that it skips some, so use a smaller range, or `input` like above. the yellow sign next to the title is minecraft's own.

## bars and text on the screen

```java
game.onMobKill(e -> {
    Data data = e.player().data();
    data.set("kills", data.number("kills", 0) + 1);
    e.player().draw("top left", data.number("kills", 0) + " kills");
});
```

| | |
|-|-|
| `player.draw("top left", "20 coins")` | text. `\n` for more lines, 256 letters at most |
| `player.draw("hotbar", 0.5, "blue")` | a bar that's half full |
| `player.draw("top left", "")` | gone |
| `player.bar("Wave 3", 0.5, "red")` | a bar at the top like for a boss, with text |
| `player.hideBar()` | gone |

- the places are `top left`, `top right`, `bottom left`, `bottom right` and `hotbar`, which is right above the food. your mod can have one thing in each, the next one replaces it
- the colors are `blue`, `green`, `pink`, `purple`, `red`, `white` and `yellow`
- it stays until you change it, the mod is reloaded or the player leaves. use [onJoin](events.md#all-of-them) to show it again
- text that doesn't fit is cut off, so keep it short

everyone can see `bar`. for `draw` players need daggry-loader or dagbric, but not your mod.

a wand with mana:

```java
Item wand = game.item("wand");

wand.onUse(e -> {
    Data data = e.player().data();
    int mana = data.number("mana", 20);
    if (mana < 5) return;
    data.set("mana", mana - 5);
    e.player().world().lightning(e.player().look(40).hit());
});

game.every(1, () -> {
    for (Player player : game.players()) {
        int mana = Math.min(20, player.data().number("mana", 20) + 1);
        player.data().set("mana", mana);
        player.draw("hotbar", mana / 20.0, "blue");
    }
});
```

drawing the same thing again sends nothing, so doing it every second is fine.

[Mana.java](../examples/Mana.java) is the bigger one: the bar is only there while you hold the wand, and a window picks the spell.

## reading it out loud

windows can be used with the keyboard and get read out by the narrator. menus only on 26.4.1. if your mod should work for everybody, have a command for the important things.

bars and drawn text are never read out.
