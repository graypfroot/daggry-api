# lamps, traps and machines

blocks that do something.

```java
import daggry.api.*;

@Mod("lamps")
class Lamps {
    void load(Game game) {
        CustomBlock lamp = game.block("ruby_lamp").like("redstone_lamp").states("off", "on").light("on", 15);

        lamp.onPower(e -> e.block().state(e.block().powered() ? "on" : "off"));
    }
}
```

pictures: `ruby_lamp.png` and `ruby_lamp_on.png`.

## what a block can react to

| | runs when | you get |
|-|-|-|
| `onUse` | a player right clicks it | `player` |
| `onPlace` | a player places it | `player` |
| `onRemove` | it's gone, [no matter how](#when-its-gone) | |
| `onStep` | a player or mob [steps on it](#steps) | `living` |
| `onPower` | redstone reaches it, or stops | |
| `every` | [again and again](#on-its-own) | |

all of them also give you `block`, `place` and `world`. and `e.block()` is this one block in the world:

| | |
|-|-|
| `state()`, `state("on")` | its [state](#states), and changing it |
| `powered()` | if it gets redstone power |
| `data()` | [things you saved](#saving-things-in-a-block) in it |
| `slots()` | what's in its [slots](menus.md#a-block-with-slots) |
| `is(lamp)`, `is("oak_door[open=true]")` | [which one](blocks.md#is-it-my-block) it is |

you get the same from `world.block(place)`, for every place you want:

```java
CustomBlock lamp = game.block("party_lamp").states("off", "on").light("on", 15);

game.command("lights_out", e -> {
    Place here = e.player().place();
    for (int x = -10; x <= 10; x++) for (int z = -10; z <= 10; z++) {
        PlacedBlock block = e.player().world().block(here.move(x, 3, z));
        if (block.is(lamp)) block.state("off");
    }
});
```

## states

a block can have a few states and switch between them while you play.

```java
CustomBlock light = game.block("touch_light").like("glass").states("off", "on").light("on", 12);

light.onUse(e -> {
    if (e.block().state().equals("on")) e.block().state("off");
    else e.block().state("on");
});
```

- call them what you want, with `a-z`, `0-9` and `_`. 2 to 16 of them
- the first one is how it starts, and it uses the normal picture
- the others have their name at the end: `touch_light_on.png`. that goes for every picture, so `front("oven_front.png")` also has `oven_front_on.png`. ones that don't exist stay like the first
- `light("on", 12)` and `power("on", 15)` are only for that state
- states are saved with the world. put new ones at the end of the list

walls, doors, tall plants and crops can't have any.

## redstone

to react to it there's `onPower`, like the lamp at the top. `powered()` also works everywhere else.

to give power there's `power`, 0 to 15. the block then works like a block of redstone for everything next to it:

```java
game.block("ruby_core").power(15);

CustomBlock sensor = game.block("mob_sensor").like("iron_block").states("off", "on").power("on", 15);

sensor.every(0.5, e -> {
    boolean near = !e.world().mobs(e.place(), 5).isEmpty();
    e.block().state(near ? "on" : "off");
});
```

the one thing that doesn't see this power is the side of a comparator.

a block that gives power and reacts to it can keep itself on through the redstone dust next to it.

## steps

```java
CustomBlock pad = game.block("jump_pad").like("slime_block").shape("slab");

pad.onStep(e -> {
    e.living().push(0, 1.2, 0);
    e.world().sound(e.place(), "entity.slime.jump");
});

CustomBlock spikes = game.block("spikes").like("iron_block");

spikes.onStep(0.5, e -> e.living().hurt(4));
```

`onStep` runs once when someone gets on it. with a number it runs again and again while they stay, here every half second.

for things you can walk through, like plants, pressure plates and [walkThrough](blocks.md#falling-sliding-bouncing) blocks, it runs when someone is in them:

```java
CustomBlock portal = game.block("home_portal").like("glass").walkThrough().light(10);

portal.onStep(e -> {
    if (e.living() instanceof Player player) player.teleport(new Place("overworld", 0.5, 100, 0.5));
});
```

pick a spot with ground under it, 100 is high up. f3 shows where you are.

**mobs step on things too.** that's why there's `living()` and no `player()`. the `instanceof` part above is how you get the player. items and arrows don't count.

## on its own

```java
CustomBlock fountain = game.block("heart_fountain").like("quartz_block");

fountain.every(2, e -> {
    e.world().particles(e.place().move(0, 1, 0), "heart", 3);
    for (Player player : e.world().players()) {
        if (player.place().distance(e.place()) < 4) player.heal(1);
    }
});
```

like `game.every`, but for each one that's placed somewhere. in seconds, 0.05 is the fastest.

it only runs while a player is close enough, same as furnaces and crops. it doesn't catch up when you come back. keep it short, somebody will place a hundred of them.

it doesn't start over when somebody puts something in. in a machine with `every(5)` the first thing takes 0 to 5 seconds, all others 5.

## saving things in a block

`e.block().data()` works like [the other data](players-and-saving.md#saving-data), but it belongs to this one block:

```java
CustomBlock crusher = game.block("crusher").like("furnace").front("crusher_front.png").states("off", "on").light("on", 8);

crusher.onUse(e -> {
    Data data = e.block().data();
    if (e.player().take("cobblestone")) {
        data.set("stones", data.number("stones", 0) + 1);
        e.block().state("on");
    }
    e.player().hint(data.number("stones", 0) + " stones inside");
});

crusher.every(2, e -> {
    Data data = e.block().data();
    int stones = data.number("stones", 0);
    if (stones == 0) return;
    data.set("stones", stones - 1);
    if (stones == 1) e.block().state("off");
    e.world().drop(e.place().ahead(1), "gravel");
});

crusher.onRemove(e -> e.world().drop(e.place(), "cobblestone", e.block().data().number("stones", 0)));
```

put cobblestone in, gravel comes out at the front, and what's left drops when you mine it.

it's saved with the world, and it moves along when a piston pushes the block. it's gone when the block is gone. a block with `falls` loses it when it falls.

only your own blocks have this. for a chest or something else use `game.data()`. for a machine people can open and put things in, there are [slots](menus.md#a-block-with-slots).

who placed it:

```java
CustomBlock safe = game.block("safe").like("iron_block");

safe.onPlace(e -> e.block().data().set("owner", e.player().uuid()));

game.onBlockBreak(e -> {
    if (!e.block().is(safe) || e.block().data().text("owner", "").equals(e.player().uuid())) return;
    e.player().hint("that's not yours");
    e.cancel();
});
```

## when it's gone

`onRemove` runs when it was mined, blown up, washed away, replaced by something else or when it starts to fall. not when a piston moves it and not when its state changes.

the block isn't there anymore, but `state()`, `data()` and `slots()` still tell you how it was. it doesn't know who did it. if you need the player or want to stop it, use [onBlockBreak](events.md#when-a-block-gets-mined).

`onPlace` is only for players. blocks that `world.set` or a command put there don't run it, and neither do ones that [grew in the world](ores.md).

## good to know

- steps, power, `onRemove` and `every` run at the end of the tick, so a few milliseconds later
- two machines that switch each other on and off are fine, they take turns
- a block with `onPower` that you set in a lit state without power finds out when something next to it changes, like minecraft's lamp. use `state("on")` if it should stay lit
- `world.set` with the block that's already there only changes its state, `onPower` and `data` don't start over. set `air` first for a fresh one
- a block that changed into something else in the meantime is left alone, `state` and `data` do nothing then
