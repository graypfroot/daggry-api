# blocks

```java
import daggry.api.*;

@Mod("gems")
class Gems {
    void load(Game game) {
        CustomBlock block = game.block("ruby_block")
            .name("Block of Ruby")
            .like("diamond_block")
            .light(7);

        block.onUse(e -> e.player().tell("shiny!"));
    }
}
```

picture at `mods/gems/ruby_block.png`. you also get the item for placing it, in the creative menu under building blocks.

ids work the same as for [items](items.md#the-id).

that's a full block. for stairs, doors, flowers and everything else there's [shape](shapes.md), and [lamps, traps and machines](machines.md) is about blocks that do something.

## like

`like("diamond_block")` is the quick way to make a block feel right. it copies from one of minecraft's blocks:

- how long it takes to mine and how well it survives explosions
- which tool it needs
- sound, light and map color
- slipperiness, walking speed and jump height on it
- whether lava starts a fire next to it. the block itself doesn't burn down

it doesn't copy the picture, the shape, the drops or anything the block does. `like("chest")` is not a chest.

anything you set yourself wins over `like`, no matter which one comes first.

it takes your own blocks too. that one also brings its picture, as long as the new block has none:

```java
CustomBlock ruby = game.block("ruby_block").like("diamond_block").light(7);

game.block("ruby_stairs").like(ruby).shape("stairs");
```

the stairs look like the block, glow like it and need the same pickaxe. blocks from other mods don't work.

## settings

| method | what it does | if you leave it out |
|-|-|-|
| `name("Block of Ruby")` | the name players see | made from the id |
| `texture("file.png")` | one picture for every side | `<block>.png` |
| `texture("top.png", "side.png", "bottom.png")` | different top, sides and bottom | |
| `front("file.png")` | a front that [looks at whoever places it](#a-front) | |
| `shape("stairs")` | [another shape](shapes.md) | a full block |
| `like("stone")` | copies a block | |
| `hardness(3)` | how long it takes to mine | 1.5, same as stone. 0 for plants, crops and torches |
| `unbreakable()` | only creative players can break it | |
| `tool("pickaxe")` | which tool is faster | no tool |
| `tool("pickaxe", "iron")` | which tool it needs to drop anything | no tool |
| `light(7)` | how bright it is, 0 to 15 | 0 |
| `sound("metal")` | the sound it makes | stone. grass for plants and crops, wood for torches |
| `sound("step", "creak.ogg")` | one of its sounds, also [your own](sounds.md) | |
| `drops("diamond", 2)` | [what it drops](#drops). `drops("diamond", 1, 3)` is 1 to 3 | itself |
| `silkTouch()` | only drops itself with [silk touch](#silk-touch) | |
| `fortune()` | drops [more with fortune](#fortune-and-xp) | |
| `xp(3, 7)` | xp when it's mined, 0 to 1000 | none |
| `slots(27)` | [keeps things in it](menus.md#a-block-with-slots) like a chest | |
| `fuel(80)` | how many items one of these smelts in a furnace, 0 to 160 | no fuel, also with `like` |
| `falls()` | falls down like sand | |
| `slippery()` | like ice | |
| `bouncy()` | like slime, without fall damage | |
| `walkThrough()` | looks solid but isn't | |

"if you leave it out" is without `like`. with it, you get whatever that block has.

## pictures

pictures work like the ones for [items](items.md#pictures). 16x16 is normal.

see-through parts work, half see-through ones too. so glass is just a picture with holes:

```java
game.block("mint_glass").like("glass");
```

two of them next to each other don't show the faces in between, and light goes through.

no picture means the purple and black squares, or the picture of the one in `like`.

the inventory shows the block itself. for another picture there, put `ruby_block_item.png` next to it.

### a front

```java
game.block("oven")
    .texture("oven_top.png", "oven_side.png", "oven_top.png")
    .front("oven_front.png");
```

the front looks at the player who places it, like a furnace. only full blocks can have one.

in events `e.place()` looks the same way as the front, so `e.place().ahead(1)` is the spot in front of it.

## hardness

some of minecraft's own, to compare:

| block | hardness |
|-|-|
| dirt | 0.5 |
| stone | 1.5 |
| deepslate | 3 |
| iron block | 5 |
| obsidian | 50 |

`0` breaks instantly. it also decides how well the block survives explosions, so `hardness(50)` is hard to blow up too. with `unbreakable()` nothing gets through, also no explosion and no piston.

## tools

tools are `pickaxe`, `axe`, `shovel` and `hoe`. levels are `wood`, `stone`, `iron` and `diamond`.

```java
game.block("crate").tool("axe");
game.block("steel").hardness(5).tool("pickaxe", "iron");
```

the crate is faster with an axe and still drops when you punch it. the steel drops nothing unless you use an iron pickaxe or better. `tool("pickaxe", "wood")` means any pickaxe will do.

calling `tool` replaces everything `like` said about tools. so `like("diamond_block").tool("pickaxe")` drops with any tool, because you didn't give a level.

## drops

```java
Item ruby = game.item("ruby");

game.block("ruby_ore").like("diamond_ore").drops(ruby, 2);
game.block("loot_box").drops("diamond").drops("emerald", 3);
```

without `drops` the block drops itself. once you use it, the block only drops what you list. call it again to add more, they all drop every time.

`drops(ruby, 1, 3)` is another number each time, up to 99, and with `drops(ruby, 0, 1)` there's sometimes nothing. for something really rare use [onBlockBreak](events.md#when-a-block-gets-mined).

### fortune and xp

```java
Item ruby = game.item("ruby");

game.block("ruby_ore").like("diamond_ore").drops(ruby, 1, 2).fortune().xp(3, 7);
```

`fortune()` gives more of what's in `drops`, as much as it does for diamonds. [crops](shapes.md#crops) have it already.

`xp(5)` is always 5. there's none with silk touch. use it together with `drops`, a block that drops itself gives xp every time someone places and mines it again.

to find it in the ground there's [game.ore](ores.md).

### silk touch

```java
Item ruby = game.item("ruby");

game.block("mint_glass").like("glass").silkTouch();
game.block("ruby_ore").like("diamond_ore").drops(ruby).silkTouch();
```

with silk touch you get the block itself. without it you get what's in `drops`, and nothing if there is no `drops`.

## sounds

`like` already takes care of this most of the time. if you want another one, these all work: `stone`, `wood`, `glass`, `metal`, `wool`, `sand`, `gravel`, `grass`, `snow`, `copper`, `deepslate`, `bamboo`, `slime_block`, `honey_block`, `amethyst_block`, `nether_bricks`.

there are more, about one for every kind of block in the game. a name that doesn't exist gets a line in the log and the block keeps its normal sound. if you have a `ding.ogg` and only forgot the `.ogg`, it's in the error list too.

for your own files there's `sound("ding.ogg")`, and `sound("step", "creak.ogg")` for only one of them. see [sounds](sounds.md#blocks).

## falling, sliding, bouncing

```java
game.block("loose_bricks").like("bricks").falls();
game.block("soap").like("bone_block").slippery();
game.block("trampoline").like("black_wool").bouncy();
game.block("secret_wall").like("stone_bricks").walkThrough();
```

- `falls` works for full blocks, pillars, slabs and carpets
- `slippery` and `bouncy` work for full blocks, pillars, slabs and stairs. a slab on the floor isn't slippery, minecraft looks at the block under it
- you can walk through a `walkThrough` block, fall through it and shoot through it. you still see it and can mine it. light goes through too

## right click

`onUse` runs when a player right clicks the block. `e.player()` is who, `e.block()` is the block and `e.place()` is where.

```java
game.block("bell_box").like("oak_planks").onUse(e -> {
    e.player().tell("ding");
});
```

a block with `onUse` uses up the click, so you have to sneak to place something against it. same as a crafting table. doors, gates, trapdoors and buttons still do their normal thing after it.

there's more a block can react to, like steps and redstone, see [lamps, traps and machines](machines.md).

## is it my block

`is` takes a name or the block itself:

```java
CustomBlock crate = game.block("supply_crate");

game.onBlockBreak(e -> {
    if (e.block().is(crate)) e.player().tell("careful with that");
    if (e.block().is("stone")) e.player().tell("just stone");
});
```

a name with `#` is a [group](recipes.md#any-kind-of-planks), so this is every kind of log:

```java
game.onBlockBreak(e -> {
    if (e.block().is("#logs") && e.player().holding().is("#axes")) e.player().hint("timber");
});
```

blocks and items have their own groups, `#logs` and `#planks` are in both. the minecraft wiki lists them under block tags and item tags. one that doesn't exist is always `false`, and the log says so once. mobs have some too, like `mob.is("#skeletons")`.

a block in the world can be asked for more than its name. the part in brackets is the same as in `/setblock`:

```java
game.onBlockClick(e -> {
    if (e.block().is("oak_door[open=true]")) e.player().tell("close it behind you");
});
```

what you leave out doesn't matter, so that's every open oak door, no matter where it faces. a word that block doesn't have is an error.

## before you delete a block

take a block out of your mod, or the mod out of the folder, and it's gone from every world that has it. the placed ones turn into air. the loader [warns you first](troubleshooting.md#some-mods-this-world-uses-are-missing) when you open the world.
