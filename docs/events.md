# events

code that runs when something happens.

## all of them

| | runs when | you get |
|-|-|-|
| `onBlockBreak` | a player mines a block | `block` `player` `place` `drop` `cancel` |
| `onBlockPlace` | a player places a block | `block` `player` `place` |
| `onBlockClick` | a player right clicks any block | `block` `player` `place` `cancel` |
| `onMobKill` | a player kills a mob, also with a bow, or when it burns or falls to death right after their hit | `mob` `player` `cause` `drop` |
| `onMobDeath` | a mob dies, also without a player. a creeper that blows itself up doesn't count | `mob` `cause` `drop` |
| `onMobHit` | a player is about to hurt a mob | `mob` `player` `damage` `cancel` |
| `onMobClick` | a player right clicks a mob | `mob` `player` `cancel` |
| `onPlayerHurt` | a player is about to get hurt | `player` `mob` `cause` `damage` `cancel` |
| `onPlayerDeath` | a player dies | `player` `mob` `cause` |
| `onRespawn` | a player is back after dying | `player` |
| `onJoin`, `onLeave` | a player opens or leaves the world | `player` |
| `onChat` | a player says something, not commands | `player` `text` `cancel` |
| `onTick` | 20 times a second | |
| `onStart` | the game is done loading | |

`cancel()` stops it from happening. a cancelled hit does no damage, a cancelled message isn't sent. a cancelled click also stops the item in the hand, like a bucket.

```java
game.onMobKill(e -> {
    if (!e.mob().is("skeleton")) return;
    e.player().tell("You boned them.");
});
```

## when a block gets mined

```java
game.onBlockBreak(e -> {
    if (!e.block().is("gravel")) return;
    if (Math.random() < 0.1) e.drop("gold_nugget", 3);
});
```

that's a 1 in 10 chance for three gold nuggets from gravel.

- the block still drops its normal stuff, yours comes on top
- it runs for every block, so check `is` first and get out early
- it only runs when a player mines something. explosions, pistons and water don't count
- it also runs in creative, and with the wrong tool
- with `cancel()` the block stays. to put something else there, cancel it and then `set` the new block

## damage

```java
game.onPlayerHurt(e -> {
    if (e.cause().equals("fall")) e.cancel();
    if (e.mob() != null && e.mob().is("zombie")) e.damage(e.damage() * 2);
});

game.onMobHit(e -> {
    if (e.player().holding().is("stick")) e.damage(20);
});
```

no fall damage, zombies hurt twice as much, and sticks are deadly.

`damage()` is before armor. `damage(5)` changes it. things that hit all the time, like lava, can run it many times in a row. `mob()` is `null` if no mob did it, so check that first.

causes are minecraft's own short names, like `fall`, `lava`, `mob`, `arrow`, `drown`, `onFire` or `player`. print `e.cause()` if you don't know one.

it doesn't run for damage you cause inside these two, so you can't get stuck in a loop.

## clicks

```java
game.onBlockClick(e -> {
    if (!e.block().is("chest")) return;
    e.player().hint("it's locked");
    e.cancel();
});
```

this runs for every block, minecraft's too. for your own blocks, [onUse](blocks.md#right-click) is easier.

## timers

```java
game.every(60, () -> game.tell("drink some water"));

game.command("countdown", e -> {
    e.tell("3...");
    game.after(1, () -> e.tell("2..."));
    game.after(2, () -> e.tell("1..."));
    game.after(3, () -> e.tell("go!"));
});
```

`after` runs once, `every` again and again. both are in seconds, `0.5` works too. they stop while the game is paused.

they give you a `Task` you can stop:

```java
game.command("party", e -> {
    Player player = e.player();
    Task hearts = game.every(0.2, () -> player.world().particles(player.place(), "heart", 3));
    game.after(5, hearts::stop);
});
```

timers you start in `load` run whenever a world is open. ones you start later are gone when the world closes.

`onTick` is for things that have to happen all the time. keep it short, 20 times a second adds up.

## running a command

```java
game.onJoin(e -> game.run("give " + e.player().name() + " bread 1"));
```

`game.run` runs any command as the server, with cheats. good for things the api can't do yet. it might run right after your code instead of immediately, so don't count on it on the next line.

## when the game starts

```java
game.onStart(() -> game.log("still works"));
```

runs once minecraft is done loading and you're about to see the title screen. no world is open yet, so `game.world()`, `game.players()`, `game.tell()`, `game.run()` and `game.data()` don't work yet. it runs again every time the mod gets live reloaded, and then a world might be open.

## writing to the log

```java
game.log("something happened");
```

prints `[your-mod] something happened`. good for checking if your code runs at all. it's in `logs/latest.log`, unless it came from `load`, [see here](troubleshooting.md#where-to-look).

## things to know

**don't wait around.** except for `onStart` when the game starts, your code runs on the same thread as the world. `Thread.sleep(5000)` freezes the whole world for five seconds.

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
    e.tell(things + " mobs, items and arrows loaded");
});
```

before you do:

- this doesn't work on 1.21.1 and 1.20.1
- a minecraft update can break this. code that only uses `daggry.api` has a much better chance of surviving
- never touch minecraft's classes in `load`, minecraft hasn't started yet. inside `onUse`, commands and so on is fine
- some names exist twice, like `Item`, `Block`, `Player` and `Mob`. write the full name of minecraft's one, like above
- the loader can't save you from everything you do in there
