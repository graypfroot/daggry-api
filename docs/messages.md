# messages

your mod runs on the server. in singleplayer that's your own game, but on a real server it's another computer. messages are for when something has to happen in the player's game.

you need this less often than you think. `player.hint`, `player.title`, `player.sound`, [menus, windows and bars](menus.md), particles and keys all work without it.

## two copies

```java
Client client = game.client();

client.onReceive("score <who> <points:number>", m -> {
    client.hint(m.text("who") + " has " + m.number("points"));
});

game.onMobKill(e -> {
    Data data = e.player().data();
    data.set("points", data.number("points", 0) + 1);
    game.send("score", e.player(), data.number("points", 0));
});
```

`game.client()` is the part that runs in the player's game. everything you do with `client` happens there, everything else happens on the server.

if a mod uses it, the game loads the mod twice, one copy for each side. **they can't see each other's variables**, also not in singleplayer. send a message instead.

calling something on the wrong side is an error that says so, like `client.tell only works in client code, use player.tell here`.

## to the player

`client.onReceive` says which messages there are and what's in them. `player.send` sends one to a player, `game.send` to everyone.

```java
Client client = game.client();
client.onReceive("warn <text:text> [loud:yes]", m -> {
    client.title("", m.text("text"));
    if (m.yes("loud", false)) client.sound("entity.ender_dragon.growl");
});

game.command("warn <who:player> <text:text>", e -> {
    Player who = e.player("who");
    if (who.canSend()) who.send("warn", e.text("text"), true);
    else who.tell(e.text("text"));
}).cheats();
```

`canSend()` is `false` if that player doesn't have your mod. then `send` does nothing.

## to the server

the same the other way round, with `game.onReceive` and `client.send`:

```java
Client client = game.client();
client.onReceive("how_laggy", m -> client.send("laggy", client.ping()));
game.onReceive("laggy <ms:number>", m -> game.tell(m.player().name() + " has " + m.number("ms") + " ms"));
game.command("laggy <who:player>", e -> e.player("who").send("how_laggy"));
```

`m.player()` is who sent it.

**don't trust what arrives.** anyone can change their own game and send whatever they want. check on the server if they're allowed to, if they're close enough and if they can pay for it. never let the message decide the price.

[TagMod.java](../examples/TagMod.java) is a whole game of tag in about 40 lines, start it with `/playtag`.

## what can be in a message

it's written like a [command](commands.md#writing-the-command): a name, then `<values>` and `[values you can leave out]`.

| type | send | read |
|-|-|-|
| `word`, or nothing | text without spaces | `text` |
| `text` | any text. it can stand anywhere here | `text` |
| `number`, `1-64` | a whole number | `number` |
| `decimal` | a number | `decimal` |
| `yes` | `true` or `false` | `yes` |
| `item` | an item or its name | `text`, gives `minecraft:bread` |
| `player` | a player or a name | `player` on the server, `text` for the name in the player's game |
| `place` | a place | `place` |

- wrong values when you send are an error right away, also an item that doesn't exist. so typos show up in singleplayer too
- wrong values that arrive are thrown away before your code runs, and the log says so once. so a `1-64` really is 1 to 64, and a `player` is online
- the same goes for messages the other side doesn't know, like when someone has an older version of your mod
- a message can have about 12000 letters. longer ones aren't sent, and the log says so
- a player who sends more than 100 at once loses the rest

an error in code that a message started never turns your mod off.

## what the client can do

| | |
|-|-|
| `onReceive(message, run)` | when a message arrives |
| `onTick(run)` | 20 times a second while you're in a world |
| `send(message, values)` | sends something to the server |
| `canSend()` | if the server has the mod |
| `name()`, `place()` | who and where the player is |
| `ping()` | how long it takes to the server and back, in milliseconds |
| `tell`, `hint`, `title`, `sound`, `draw` | like the ones on [players](players-and-saving.md#players), only for this player |
| `setting("loud", true)` | a [setting](settings.md#on-a-server) every player has for themselves |

`game.after` and `game.every` work in client code too, inside `onReceive` and `onTick`. they end when the player leaves the server. timers from `load` run on the server.

only `onReceive`, `onTick` and `setting` can be used directly in `load`, the rest has to be inside them.

## packets

minecraft's own messages are called packets. `onPacket` shows you the ones between a player and the server:

```java
game.onPacket("punch", e -> {
    if (!e.player().holding().is("blaze_rod")) return;
    e.player().world().particles(e.player().look(20).hit(), "flame", 5);
});

game.onPacket("system_chat", e -> {
    if (e.player().data().yes("quiet", false)) e.cancel();
});
```

| | |
|-|-|
| `player()` | whose connection it is |
| `fromPlayer()` | `true` if the player sent it, `false` if it's on the way to them |
| `id()`, `is("attack")` | which one it is |
| `cancel()` | it never arrives |
| `raw()` | minecraft's own object |

the names are the ones from 26.4.1, also on older versions. the log tells you if one doesn't exist. a few have the same name in both directions, so check `fromPlayer()`.

- try the normal [events](events.md) first. packets are for the things those don't cover
- minecraft can't live without some packets, like `keep_alive`. cancelling those does nothing and the log says so
- only look at `raw()`, don't change it. other players can get the same object
- what's inside `raw()` can't be used on 1.21.1 and 1.20.1, [same as the rest of minecraft's code](events.md#using-minecrafts-own-code)
- it only runs on the server
