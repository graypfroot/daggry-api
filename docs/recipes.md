# recipes

crafting table and furnace. they show up in the recipe book like any other recipe, once you've had one of the ingredients.

## with a shape

```java
Item ruby = game.item("ruby");

game.craft("diamond_pickaxe")
    .shape("rrr",
           " s ",
           " s ")
    .with('r', ruby)
    .with('s', "stick");
```

every letter is one slot, a space is an empty slot. `with` says what each letter is.

- 1 to 3 rows, 1 to 3 letters each, all rows the same length
- every letter you use needs a `with`, and every `with` needs to be used
- a shape smaller than 3x3 works anywhere in the grid, and a 2x2 one fits in the inventory too

## without a shape

```java
Item ruby = game.item("ruby");

game.craft(ruby, 2).from("diamond").from("redstone", 4);
```

the order doesn't matter. `from("redstone", 4)` means four slots with one redstone each, not a stack of four. nine ingredients is the most that fits.

use `shape` or `from`, not both in one recipe.

## how many you get

the number after the item: `game.craft(ruby, 9)` makes nine. leave it out for one. don't make it more than the item can stack to, or you get nothing. a recipe for 2 swords won't work.

## any kind of planks

put a `#` in front to use one of minecraft's item tags, which are groups of items:

```java
game.craft("chest", 4).shape("ll", "ll").with('l', "#logs");
```

`#planks`, `#logs`, `#wool` and `#coals` are some of them. the minecraft wiki has the full list under item tags.

## furnace

```java
Item dough = game.item("dough");

game.smelt(dough, "bread");
game.smelt("rotten_flesh", "leather");
```

takes 10 seconds and gives a little xp, like most furnace recipes. normal furnace only, it doesn't work in a blast furnace, smoker or campfire.

## there and back

```java
Item ruby = game.item("ruby");
CustomBlock block = game.block("ruby_block");

game.craft(block).shape("rrr", "rrr", "rrr").with('r', ruby);
game.craft(ruby, 9).from(block);
```

## when a recipe is wrong

| mistake | what happens |
|-|-|
| an item or tag that doesn't exist | that recipe is skipped, the log says which name was wrong, everything else works |
| a broken shape, no ingredients, a missing `with` | the mod doesn't load and the log says why |

recipes can be changed while the game runs, no restart.
