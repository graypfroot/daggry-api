# mobs and worlds

## getting a world

```java
game.command("storm", e -> {
    World world = e.player().world();
    world.rain(true);
    world.lightning(e.player().place().move(5, 0, 0));
}).cheats();
```

`player.world()` and `mob.world()` give you the one they're in. `game.world("the_nether")` gives you one by name: `overworld`, `the_nether` or `the_end`. only while a world is open.

## blocks

```java
game.command("hole", e -> {
    World world = e.player().world();
    for (int i = 1; i <= 5; i++) {
        Place under = e.player().place().move(0, -i, 0);
        if (world.block(under).is("bedrock")) return;
        world.mine(under);
    }
}).cheats();
```

| | |
|-|-|
| `block(place)` | the block there, `air` if it's empty |
| `set(place, "stone")` | puts a block there, also your own ones |
| `set(place, "oak_stairs[facing=east]")` | one that looks a certain way, with the same words as in `/setblock` |
| `mine(place)` | breaks it and drops its stuff. works on everything, also bedrock |

these only look at the position in the [place](players-and-saving.md#places), not at the world in it. above and below the world, `block` gives you `void_air`.

`set` places a whole door, and fences connect to what's next to them. a flower without ground under it stays until something next to it changes, a tall plant pops off right away.

the block you get knows more than its name:

```java
game.command("where_to", e -> {
    PlacedBlock block = e.player().world().block(e.player().place());
    if (block.is("powered_rail[powered=true]")) e.tell("full speed");
    else if (block.powered()) e.tell("there's redstone");
});
```

for your own blocks it also has [states and data](machines.md#what-a-block-can-react-to).

## things you can do

| | |
|-|-|
| `spawn("zombie", place)` | spawns a mob and gives it to you |
| `drop(place, "diamond", 3)` | drops items |
| `explode(place, 4)` | an explosion. tnt is 4, a creeper 3 |
| `explode(place, 4, false)` | one that leaves the blocks alone, but still hurts |
| `lightning(place)` | lightning, with fire |
| `sound(place, "block.note_block.bell")` | a sound everyone nearby hears, also [your own](sounds.md), and with volume and pitch |
| `particles(place, "heart", 10)` | ten hearts |
| `time()`, `time(1000)` | time of day, 0 to 23999. 1000 is morning, 13000 is night |
| `raining()`, `rain(true)` | the weather |
| `players()` | everyone in this world |
| `mobs()`, `mobs(place, 20)` | all loaded mobs, or the ones within 20 blocks |

names for sounds and particles are the ones from `/playsound` and `/particle`. a few particles like `dust` need extra settings and don't work yet.

## mobs

```java
game.command("bob", e -> {
    Mob bob = e.player().world().spawn("pig", e.player().place());
    bob.name("Bob");
    bob.effect("speed", 60, 3);
}).cheats();
```

mobs and players can do all of this:

| | |
|-|-|
| `name()` | their name |
| `place()`, `teleport(place)` | where they are, also works between worlds |
| `world()` | the world they're in |
| `health()`, `health(5)`, `maxHealth()` | 2 is one heart |
| `heal(4)` | gives health back |
| `hurt(4)` | damage that goes straight through armor |
| `hurt(4, player)` | damage that counts as done by that player, armor helps against it |
| `kill()` | dead, no matter what |
| `burn(5)` | on fire for 5 seconds, `burn(0)` puts it out |
| `effect("speed", 30)`, `effect("speed", 30, 2)` | an effect for 30 seconds, the last number is the level |
| `clearEffects()` | all of them gone |
| `push(0, 1, 0)` | a push, 1 up is a decent jump |

there's more on [looking, moving and hiding](moving.md).

only mobs:

| | |
|-|-|
| `is("zombie")`, `id()` | which kind |
| `name("Bob")` | a name tag |
| `remove()` | gone, without dying or dropping anything |

`spawn` also takes things that aren't alive, like `tnt`, `minecart` or `boat` if your version has it. health and effects do nothing on those.

on peaceful, monsters are gone again right after you spawn them.

a mob you keep in a variable can die or unload while you're not looking. using it then does nothing. get it fresh with `mobs()` if it's been a while.
