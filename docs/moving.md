# looking, moving and hiding

all of this works for players and mobs.

## what they look at

```java
game.command("zap", e -> {
    Look look = e.player().look(30);
    if (look.living() != null) look.living().hurt(4, e.player());
    e.player().world().particles(look.hit(), "flame", 10);
}).cheats();
```

`look(30)` goes up to 30 blocks, 128 is the most. it stops at the first block or the first mob or player.

| | |
|-|-|
| `hit()` | the exact spot |
| `place()` | where the block, mob or player is |
| `block()` | the block, or `air` if it hit something else |
| `living()` | the mob or player, or `null` |
| `mob()`, `player()` | the same, if it's one of those |

you always get a `Look`, also when there's nothing. then `hit()` is where it ended.

for players it uses what was on their screen, so it's right [with lag](multiplayer.md#lag) too. `player.saw(mob)` is where they saw that one.

without a player: `world.look(place, 30)` goes where the place points. `mob.eyes()` is a good start.

## moving

| | |
|-|-|
| `push(0, 1, 0)` | a push, they keep flying on their own |
| `move(0, 0, 3)` | three blocks at once, but not through walls. `false` if something was in the way |
| `teleport(place)` | anywhere, also into walls |
| `speed()` | blocks a second |
| `grounded()` | if they stand on something |
| `fits(place)` | if they would fit there without being in a wall, also far away |
| `predict(0.5)` | where they'll be in half a second if they keep going. 5 seconds at most |

```java
game.command("dash", e -> {
    Player player = e.player();
    Place ahead = player.place().ahead(5);
    player.move(ahead.x() - player.place().x(), 0, ahead.z() - player.place().z());
}).cheats();
```

`move` can go 32 blocks at most, more is an error. use `teleport` for that. it's good for a single step. if something should move a player for longer, `push` feels better.

players can't be held in the air for more than a few seconds on a server, minecraft kicks them for flying.

### walking somewhere

```java
game.command("come", e -> {
    for (Mob mob : e.player().world().mobs(e.player().place(), 20)) mob.walkTo(e.player().place(), 1.2);
}).cheats();
```

`walkTo` is for mobs. the second number is how fast, 1 is normal. it gives you `false` if they can't get there, and then they go as far as they can. for places far away it can't know that yet and says `true`. one call is enough, they give up after about 10 seconds without getting anywhere. things that don't walk, like slimes, ghasts or armor stands, ignore it.

### places

| | |
|-|-|
| `place.ahead(5)` | 5 blocks in the direction it looks |
| `place.distance(other)` | how far apart they are. endless if it's another world |

## when a player moves

```java
game.onPlayerMove(e -> {
    double before = Math.hypot(e.from().x(), e.from().z());
    double now = Math.hypot(e.to().x(), e.to().z());
    if (now < 500 || now <= before) return;
    e.player().hint("that's far enough");
    e.cancel();
});
```

that's a border 500 blocks from the middle. the `now <= before` lets people who are already outside walk back. without it they would be stuck.

it runs when their position changes, at most once a tick. `from()` and `to()` are the places, `cancel()` puts them back. it also runs when they ride something or get teleported with a command or a portal, but not for `teleport` and `move` from a mod, also not another mod's.

## hiding

```java
game.command("vanish", e -> {
    Player player = e.player();
    if (player.hidden()) player.show();
    else player.hide();
}).cheats();
```

| | |
|-|-|
| `hide()` | nobody sees them, also people who join later |
| `show()` | back to normal |
| `hidden()` | if your mod hides them from everyone |
| `hideFrom(player)` | only that player doesn't see them |
| `showTo(player)` | that player sees them, also after `hide()` |
| `seenBy()` | the players who have them on their screen right now |

hidden players are gone from the world, the tab list and the locator bar, and you can't hear their steps or hit them. join messages, `/list` and name suggestions in the chat still give them away.

it stays until you `show` them, they leave, the mod gets reloaded or the world closes. it doesn't matter if the other players leave and come back. if two mods hide the same player, both have to show them again.
