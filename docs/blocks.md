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

ids work the same as for [items](items.md#the-id). blocks are always a full cube.

## like

`like("diamond_block")` is the quick way to make a block feel right. it copies from one of minecraft's blocks:

- how long it takes to mine and how well it survives explosions
- which tool it needs
- sound, light and map color
- slipperiness, walking speed and jump height on it
- whether lava sets it on fire

it doesn't copy the picture, the shape, the drops or anything the block does. `like("chest")` is not a chest.

anything you set yourself wins over `like`, no matter which one comes first. it only takes minecraft's blocks, not ones from mods.

## settings

| method | what it does | if you leave it out |
|-|-|-|
| `name("Block of Ruby")` | the name players see | made from the id |
| `texture("file.png")` | one picture for every side | `<block>.png` |
| `texture("top.png", "side.png", "bottom.png")` | different top, sides and bottom | |
| `like("stone")` | copies a minecraft block | |
| `hardness(3)` | how long it takes to mine | 1.5, same as stone |
| `tool("pickaxe")` | which tool is faster | no tool |
| `tool("pickaxe", "iron")` | which tool it needs to drop anything | no tool |
| `light(7)` | how bright it is, 0 to 15 | 0 |
| `sound("metal")` | the sound it makes | stone |
| `drops("diamond", 2)` | what it drops | itself |
| `fuel(80)` | how many items one of these smelts in a furnace, 0 to 160 | no fuel, also with `like` |

"if you leave it out" is without `like`. with it, you get whatever that block has.

## hardness

some of minecraft's own, to compare:

| block | hardness |
|-|-|
| dirt | 0.5 |
| stone | 1.5 |
| deepslate | 3 |
| iron block | 5 |
| obsidian | 50 |

`0` breaks instantly. it also decides how well the block survives explosions, so `hardness(50)` is hard to blow up too. there's no way to make a block unbreakable.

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

fortune and silk touch don't change anything on custom blocks yet. for random drops use [onBlockBreak](events.md#when-a-block-gets-mined).

## sounds

`like` already takes care of this most of the time. if you want another one, these all work: `stone`, `wood`, `glass`, `metal`, `wool`, `sand`, `gravel`, `grass`, `snow`, `copper`, `deepslate`, `bamboo`, `slime_block`, `honey_block`, `amethyst_block`, `nether_bricks`.

there are more, about one for every kind of block in the game. a name that doesn't exist gets a line in the log and the block keeps its normal sound.

## right click

`onUse` runs when a player right clicks the block. `e.player()` is who, `e.block()` is the block and `e.place()` is where.

```java
game.block("bell_box").like("oak_planks").onUse(e -> {
    e.player().tell("ding");
});
```

a block with `onUse` uses up the click, so you have to sneak to place something against it. same as a crafting table.

## is it my block

`is` takes a name or the block itself:

```java
CustomBlock crate = game.block("supply_crate");

game.onBlockBreak(e -> {
    if (e.block().is(crate)) e.player().tell("careful with that");
    if (e.block().is("stone")) e.player().tell("just stone");
});
```

## before you delete a block

take a block out of your mod, or the mod out of the folder, and it's gone from every world that has it. the placed ones turn into air. the loader [warns you first](troubleshooting.md#some-mods-this-world-uses-are-missing) when you open the world.
