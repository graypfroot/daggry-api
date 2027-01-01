# events

code that runs when something happens.

## when a block gets mined

```java
game.onBlockBreak(e -> {
    if (!e.block().is("gravel")) return;
    if (Math.random() < 0.1) e.drop("gold_nugget", 3);
});
```

that's a 1 in 10 chance for three gold nuggets from gravel.

| | |
|-|-|
| `e.block()` | the block. `e.block().is("stone")` checks it, `e.block().id()` gives `minecraft:stone` |
| `e.player()` | who mined it |
| `e.drop("diamond")` | drops something extra where the block was |
| `e.drop("diamond", 3)` | three of them |

- the block still drops its normal stuff, yours comes on top
- it runs for every block, so check `is` first and get out early
- it only runs when a player mines something. explosions, pistons and water don't count
- it also runs in creative
- it runs even if the player used the wrong tool
- you can't stop the block from breaking

## when the game starts

```java
game.onStart(() -> game.log("still works"));
```

runs once minecraft is done loading and you're about to see the title screen. no world is open yet, so no players and no `game.data()`. it runs again every time the mod gets live reloaded, and then a world might be open.

## writing to the log

```java
game.log("something happened");
```

prints `[your-mod] something happened`. good for checking if your code runs at all. it's in `logs/latest.log`, unless it came from `load`, [see here](troubleshooting.md#where-to-look).

## things to know

**don't wait around.** except for `onStart`, your code runs on the same thread as the world. `Thread.sleep(5000)` freezes the whole world for five seconds.

**don't hold on to players.** when someone dies, minecraft makes a new player and the one you kept is useless. use `e.player()` every time and remember the name if you need to.

**variables don't last.** a normal variable in your mod is gone after a restart and after a live reload. use [data](players-and-saving.md#saving-data) for things that should stay.

**errors turn the mod off.** if your code throws, the loader turns off that one mod and says where it broke. the rest keeps running. [more here](troubleshooting.md#your-mod-got-turned-off).

## using minecraft's own code

the api doesn't cover everything. mods can also use minecraft's own classes directly:

```java
game.command("loaded", e -> {
    var server = net.minecraft.client.Minecraft.getInstance().getSingleplayerServer();
    int things = 0;
    for (var world : server.getAllLevels())
        for (var entity : world.getAllEntities()) things++;
    e.tell(things + " mobs, items and players loaded");
});
```

before you do:

- this doesn't work on 1.21.1 and 1.20.1
- a minecraft update can break this. code that only uses `daggry.api` has a much better chance of surviving
- never touch minecraft's classes in `load`, minecraft hasn't started yet. inside `onUse`, commands and so on is fine
- some names exist twice, like `Item`, `Block` and `Player`. write the full name of minecraft's one, like above
- the loader can't save you from everything you do in there
