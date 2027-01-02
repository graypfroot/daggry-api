# multiplayer

your mods work on servers and in worlds you open to lan. most mods don't need any changes for it.

## who needs what

**the server needs the mods.** players only need them sometimes:

| the mod uses | what players need |
|-|-|
| only commands, events, timers, saving and so on | nothing, they can join with normal minecraft |
| items or blocks | [daggry-loader](https://github.com/graypfroot/daggry-loader) or [dagbric](https://github.com/graypfroot/dagbric), and the same mod file with its pictures |
| keys or [messages](messages.md) | the same, but they can still join without it. those things just don't work for them |
| [menus](menus.md), `player.bar` | nothing |
| [windows](menus.md#windows) | nothing on 26.4.1, dagbric on 1.21.1 and 1.20.1 |
| `player.draw` | daggry-loader or dagbric, but not the mod |
| [your own sounds](sounds.md) | the mod to hear them, they can still join without it |
| [ores and plants](ores.md) | the same as for the block. nothing for minecraft's blocks |

if someone joins without the items or blocks, they get a list of the files that are missing:

```
this server needs these in your mods folder:

RubyMod.java

ask the server owner for the files.
```

the server never sends mods to players by itself. a mod is a program, and nobody should get one on their computer just by joining.

mods only the player has are fine. their items don't show up in the creative menu there.

## running a server

you need minecraft 26.4.1's `server.jar` and a java 25 **jdk**. a jre can't compile mods, and the server says so if you use one.

1. put `daggry-loader.jar` from the [releases](https://github.com/graypfroot/daggry-loader/releases/latest) next to `server.jar`
2. make a folder called `mods` there and put your mods in it, with the picture folders
3. start it with the loader instead of the server:

```
java -jar daggry-loader.jar nogui
```

memory settings go in front like always, `java -Xmx4G -jar daggry-loader.jar nogui`.

on a fabric server, put the [dagbric](https://github.com/graypfroot/dagbric) jar for your version and your mods with their picture folders in `mods`. you need a jdk for that too: java 25 for 26.4.1, java 21 for 1.21.1, java 17 for 1.20.1.

if a mod with items or blocks is missing, or doesn't compile, the server doesn't start. that way those blocks don't disappear from the world. it tells you what to do.

## different files

numbers like damage and durability come from each player's own file, the server's are the ones that count. with an old file the tooltips are wrong and they mine at the old speed. they're told when they join.

if a block has another `shape`, other `states`, or a `front` or `walkThrough` in only one of the files, they can't join until they have the same one.

if your mod has [settings](settings.md#on-a-server) that decide which items exist, players need the same ones. they're told which line to change.

## the settings

the first start makes `daggry.properties` next to `server.properties`:

| | |
|-|-|
| `live-reload=off` | `on` loads changed mods as soon as you save them |
| `lag-compensation=on` | see [lag](#lag) |
| `mods-message=` | extra text for players who are missing mods, like where to get them |

## the /daggry command

for operators and the console. in your own world, only for you, also not through `/execute as` or a command block.

| | |
|-|-|
| `/daggry` | which mods there are, and which ones had errors |
| `/daggry errors` | what went wrong |
| `/daggry reload` | loads the mods you changed |
| `/daggry on ruby` | turns a mod back on |
| `/daggry settings ruby` | shows and changes its [settings](settings.md#changing-them-in-the-game) |

## changing mods while people play

saving a file only changes it right away when you're alone in your world. on a server, or with guests, you get a message that it changed and `/daggry reload` loads it. if the new version has an error, the old one keeps running.

players who have the mod too keep their old version until they replace the file. messages that don't fit anymore are skipped, and the log says so once. if items or blocks changed, they're told when they join. new ones, or another `shape`, `states`, `front` or `walkThrough`, only count after the server restarted. from then on players need the new file, until then the old one fits.

on someone else's server, your own changes load after you leave.

## opening your world to lan

works like a server. everyone who joins needs the files if your mods have items or blocks.

## errors on a server

in singleplayer an error turns the mod off. on a server it stays on and only the thing that broke is skipped, so one player can't turn off the shop for everybody. operators see the error in the chat, and `/daggry errors` lists it.

## lag

what a player sees is always a bit old. with a slow connection they hit a mob that has already walked on, and minecraft ignores the hit.

the server remembers where everything was for a moment and counts the hit if it was in reach on their screen. that goes up to about half a second back. it's on by default and only for hitting and clicking mobs and players. bows, spears and sweeping don't use it.

`player.ping()` is measured all the time, so it's right after a second or two. minecraft's own number takes minutes.

## writing mods for it

- `e.player()` is whoever did it. there can be many, so don't keep "the player" in one variable. use `player.data()`, or a map with `player.uuid()`
- names can change, `uuid()` can't. save that one
- put `.cheats()` on commands and keys that not everyone should use, or check `player.canCheat()`
- `player.online()` is `false` once they left. using them then does nothing
- a mod can't use `net.minecraft.client` on a server, it doesn't exist there

[messages](messages.md) is about code that runs in the player's game. [looking and moving](moving.md) has the rest.

## proxies

behind velocity, bungeecord and others like that, the server can't ask players which mods they have. mods with items or blocks don't work there, and neither do keys and messages. everything else does.
