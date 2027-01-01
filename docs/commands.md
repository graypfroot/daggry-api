# commands

```java
game.command("roll [sides:2-1000]", e -> {
    int sides = e.number("sides", 6);
    e.tell("you rolled " + (1 + (int) (Math.random() * sides)));
});
```

`/roll` rolls a six sided die, `/roll 20` a twenty sided one. players get suggestions and red text for wrong input without you doing anything.

## writing the command

the text says how the command looks. you can leave out the `/`.

| you write | it means |
|-|-|
| `home` | a word that has to be typed exactly, lowercase |
| `<name>` | a value you have to give |
| `[name]` | a value you can leave out |
| `<name:type>` | a value of a certain type |

- it starts with a normal word
- values you can leave out go at the end
- values can go between words: `clan <name> join`

## types

| type | what fits | how to read it |
|-|-|-|
| `word`, or nothing | one word: letters, numbers, `_` `-` `.` `+` | `e.text("name")` |
| `text` | the rest of the line, so nothing can come after it | `e.text("name")` |
| `number` | whole numbers | `e.number("name")` |
| `1-64` | whole numbers from 1 to 64, both included | `e.number("name")` |
| `decimal` | numbers like `2.5` | `e.decimal("name")` |
| `player` | a player that's online, `@s` and `@p` work too | `e.player("name")` |
| `item` | an item, with suggestions | `e.text("name")`, gives `minecraft:stone` |

ranges can't be negative. use `number` and check it yourself.

## reading values

for `<values>`, just ask for them. for `[values]`, say what you want when it wasn't typed:

```java
game.command("say_twice <message:text>", e -> {
    e.tell(e.text("message"));
    e.tell(e.text("message"));
});

game.command("snack [count:1-64]", e -> {
    e.player().give("cookie", e.number("count", 1));
});
```

`e.has("count")` tells you if it was typed. reading a value that wasn't typed, without a default, turns your mod off.

`e.tell` answers whoever ran the command. `e.player()` is the player who ran it. if that wasn't a player, a command block for example, they get `only a player can use that` and nothing breaks.

## only with cheats

```java
game.command("gift <who:player> <what:item> [count:1-64]", e -> {
    Player who = e.player("who");
    who.give(e.text("what"), e.number("count", 1));
    who.tell("you got a gift!");
}).cheats();
```

with `.cheats()` the command only works where cheats are allowed. without it everyone can use it, so put it on everything that gives items or helps you cheat.

## commands with parts

make one command for each:

```java
game.command("warp set <name>", e -> {
    game.data().set(e.text("name"), e.player().place());
    e.tell("saved " + e.text("name"));
});

game.command("warp remove <name>", e -> {
    game.data().remove(e.text("name"));
    e.tell("removed " + e.text("name"));
});

game.command("warp go <name>", e -> {
    Place to = game.data().place(e.text("name"), null);
    if (to == null) e.tell("no warp called " + e.text("name"));
    else e.player().teleport(to);
});
```

if two commands have a value in the same spot, that value needs the same name and type in both.

## names that are taken

minecraft's commands win. if you make `/give` or `/team`, yours is skipped and the log says so. same for two mods with the same command, the first one loaded gets it. mods load in order of their file names.

commands can be added, changed and removed while the game runs, no restart.
