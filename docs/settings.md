# settings

numbers and switches that people can change without touching your code.

```java
import daggry.api.*;

@Mod("coins")
class Coins {
    void load(Game game) {
        Setting each = game.setting("coins_per_kill", 5);

        game.onMobKill(e -> {
            Data data = e.player().data();
            data.set("coins", data.number("coins", 0) + each.number());
            e.player().hint(data.number("coins", 0) + " coins");
        });
    }
}
```

kill something and you have 5 coins. the 5 is in `mods/coins.txt` now, the loader made that file:

```
# settings for coins
# they count as soon as you save. delete a line to get the normal one back

# normally 5, can be a whole number
coins_per_kill = 5
```

save the file and it counts, also while the game runs.

keep the `Setting` in a variable and read it when you need it, like `each` above. then it's always the newest one. names can only use `a-z`, `0-9` and `_`.

## kinds

the second value is the normal one, and it says what kind it is:

| | read it with | |
|-|-|-|
| `game.setting("hints", true)` | `yes()` | `on` or `off` |
| `game.setting("coins", 5)` | `number()` | a whole number |
| `game.setting("speed", 1.5)` | `decimal()` | a number |
| `game.setting("welcome", "hi")` | `text()` | any text, in one line |
| `game.setting("blocked", "the_end, the_nether")` | `list()` | several, with commas |

and you can say more about it:

```java
game.setting("coins_per_zombie", 5).between(0, 100).about("what a zombie gives");
game.setting("level", "normal").choices("easy", "normal", "hard");
```

| | |
|-|-|
| `between(0, 100)` | for numbers, from where to where |
| `choices("easy", "normal", "hard")` | for text, only these. the normal one has to be in there |
| `about("what a zombie gives")` | a line above it in the file |

[Timber.java](../examples/Timber.java) lets whole trees fall, with a number, a switch and a choice.

## which items there are

you can read a setting in `load` too:

```java
if (game.setting("garlic", true).about("the garlic plant").yes()) {
    game.item("garlic").food(2);
}
```

change that one and the mod loads again, like after [saving the code](live-reload.md). new items need a restart as always.

careful, turning blocks off takes them out of the world. you [get asked](troubleshooting.md#some-mods-this-world-uses-are-missing) before that happens.

## changing them in the game

| | |
|-|-|
| `/daggry settings` | all settings of all mods |
| `/daggry settings coins` | a window for these. in the console, or for someone who can't see [windows](menus.md#windows), it's a list |
| `/daggry settings coins coins_per_kill 10` | changes one |

for operators and the console. in your own world, only for you. guests can't get around that with `/execute as`, and command blocks can't either.

if a mod [got turned off](troubleshooting.md#your-mod-got-turned-off) because of an error, you get the list instead of the window. changing one still works, and if `load` reads it the mod is back on.

## on a server

`game.setting` is the server's file, the ones in the players' folders don't matter. if items depend on one, players need the same value, and they're told which line to change.

editing the file counts right away there too. only if `load` reads the setting it waits for `/daggry reload`.

**what `load` reads is sent to everyone who joins**, so never read a password in there. keep the `Setting` and read it later. operators can see all of them with `/daggry settings`.

`client.setting` is the other way round. everyone has their own, in their own file, and only [client code](messages.md#two-copies) can read it:

```java
Client client = game.client();
Setting loud = client.setting("loud", true).about("a sound when someone says your name");

client.onReceive("called", m -> {
    if (loud.yes()) client.sound("block.note_block.pling");
});
```

## what goes wrong

a value of the wrong kind never breaks anything. the normal one is used, and the log and the [error list](troubleshooting.md#where-to-look) say which line it is:

```
coins.txt line 5: coins_per_kill has to be a whole number, not lots. using 5
```

a value your code can't work with is different, like `-1` seconds for `game.every` in `load`. then the mod doesn't load. put a better one in the file and save it, and the mod is back. with `between` it doesn't get that far.

the loader adds lines that are missing. it doesn't touch what people wrote, not even a note behind a value like `10 # a lot`. if you change a normal value in your code, it changes in every file where nobody picked another one. a new `about` only shows up in new files.

don't use settings for things your code changes, that's what [data](players-and-saving.md#saving-data) is for.
