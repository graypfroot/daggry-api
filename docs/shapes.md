# stairs, doors, plants and more

```java
import daggry.api.*;

@Mod("marble")
class Marble {
    void load(Game game) {
        CustomBlock marble = game.block("marble").hardness(2).tool("pickaxe", "wood");
        CustomBlock slab = game.block("marble_slab").like(marble).shape("slab");
        CustomBlock stairs = game.block("marble_stairs").like(marble).shape("stairs");

        game.craft(slab, 6).shape("mmm").with('m', marble);
        game.craft(stairs, 4).shape("m  ", "mm ", "mmm").with('m', marble);

        game.cut(slab, 2).from(marble);
        game.cut(stairs).from(marble);
    }
}
```

one picture for all three, `mods/marble/marble.png`.

`shape` is what it is, `like` is how it feels. only `shape` makes stairs, `like("oak_stairs")` alone is still a full block.

## all shapes

| shape | |
|-|-|
| `slab` | half a block, two make a full one and drop two |
| `stairs` | with corners |
| `wall` | connects to other walls, panes and gates |
| `fence` | [wood or not](#wood-or-not) decides which fences it connects to |
| `fence_gate` | connects to every fence, and to walls |
| `pane` | thin, like a glass pane |
| `carpet` | |
| `pillar` | a full block that can lie down, like a log |
| `door`, `trapdoor` | open with a click and with redstone |
| `button`, `pressure_plate` | give redstone power |
| `ladder` | |
| `torch` | stands on the floor or hangs on a wall. set `light` yourself, or use `like("torch")` |
| `plant`, `tall_plant` | [plants](#plants) |
| `crop` | [crops](#crops) |
| `cube` | a full block, same as leaving it out |

the names are the last part of minecraft's own, `oak_fence_gate` is a `fence_gate`. in the creative menu, plants are under natural blocks, torches and ladders under functional blocks and the rest under building blocks.

everything else from [blocks](blocks.md#settings) works the same. a few things only make sense for some shapes, like a `front` or `falls`. you get an error if it doesn't fit.

## pictures

| shape | picture |
|-|-|
| `slab`, `stairs`, `pillar` | one, or `texture("top.png", "side.png", "bottom.png")` |
| `carpet`, `pressure_plate` | the same, but you only see the top one |
| `wall`, `fence`, `fence_gate`, `button` | the same, but you only see the side one |
| `pane`, `trapdoor`, `ladder` | one |
| `torch` | one, with the torch in the middle like minecraft's |
| `door`, `tall_plant` | one that's twice as high as wide, 16x32 |
| `plant` | one, mostly see-through |
| `crop` | [one for each step](#crops) |

slabs, stairs, walls, fences, gates, panes, carpets, buttons and plates are fine with the picture of the block in `like`. the rest looks odd without its own.

a picture for the inventory is called `marble_door_item.png`. doors and plants make one from the big picture if you leave it out.

## wood or not

a block you mine with an axe counts as wood. that's the case with `tool("axe")` and with `like("oak_planks")`.

| | wood | not wood |
|-|-|-|
| `fence` | connects to wooden fences | connects to the ones that aren't wood, like nether brick |
| `button` | stays pressed for 1.5 seconds, arrows press it too | 1 second, only by hand |
| `pressure_plate` | everything, also items and arrows | only players and mobs |
| `door` | villagers use it | they don't |

## doors

```java
Item key = game.item("vault_key");
CustomBlock door = game.block("vault_door").like("iron_block").shape("door");

game.onBlockClick(e -> {
    if (!e.block().is(door) || e.player().holding().is(key)) return;
    e.player().hint("you need a key");
    e.cancel();
});
```

every door opens by hand, also one that's `like("iron_block")`. only `like("iron_door")` needs redstone. trapdoors are the same.

a door counts as one block. it drops once, and [events](events.md) run once for it.

## plants

```java
CustomBlock tulip = game.block("blue_tulip").shape("plant");
CustomBlock cattail = game.block("cattail").shape("tall_plant").growsOn("sand", "dirt", "grass_block");
```

you can walk through them, they break at once and pop off when the block under them is gone.

they stand on dirt, grass and farmland. with `growsOn` only on what you list, so write `grass_block` too if you want that. groups like `"#sand"` work, and so do your own blocks.

to find them in the world there's [game.plant](ores.md#plants).

plants don't grow or spread by themselves. [every](machines.md#on-its-own) can do that:

```java
Item berry = game.item("gold_berry").food(2);
CustomBlock bush = game.block("gold_bush").shape("plant").states("empty", "ripe");

bush.every(30, e -> {
    if (Math.random() < 0.2) e.block().state("ripe");
});

bush.onUse(e -> {
    if (!e.block().state().equals("ripe")) return;
    e.block().state("empty");
    e.player().give(berry, 2);
});
```

pictures: `gold_bush.png` and `gold_bush_ripe.png`. more about that in [states](machines.md#states).

## crops

```java
Item tomato = game.item("tomato").food(3);
CustomBlock seeds = game.block("tomato_seeds").shape("crop").drops(tomato, 2);

game.craft(seeds).from(tomato);
```

the block is the seeds. it grows on farmland like wheat does, faster with water nearby, and bone meal works.

| picture | |
|-|-|
| `tomato_seeds.png` | the seeds in the inventory |
| `tomato_seeds_0.png`, `tomato_seeds_1.png`, ... | how it grows. up to 8, the last one is ripe |

mine it too early and you get the seeds back. a ripe one gives seeds, often a few more, and everything from `drops`. fortune gives more seeds. farmers harvest them too, but they only plant minecraft's own again.

to know if it's ripe, ask for `age=7`. that's always the last one, no matter how many pictures there are:

```java
Item corn = game.item("corn").food(2);
CustomBlock field = game.block("corn_seeds").shape("crop").drops(corn);

field.onUse(e -> {
    if (!e.block().is(field.id() + "[age=7]")) return;
    e.world().set(e.place(), field);
    e.player().give(corn);
});
```

that's picking corn with a right click. it starts over without planting it again. `onUse` uses up the click, so for bone meal you have to sneak now.

## changing the shape later

blocks that are already in a world become the new shape when you restart. they all look in the same direction then, and half a door stays half a door until something next to it changes.
