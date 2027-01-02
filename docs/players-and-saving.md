# players and saving

## players

you get a player from almost everything: `e.player()` in items, blocks, commands, keys and events.

```java
game.command("starter", e -> {
    Player player = e.player();
    player.give("stone_pickaxe");
    player.give("torch", 32);
    player.tell("good luck " + player.name());
});
```

| | |
|-|-|
| `name()` | their name |
| `uuid()` | an id that stays the same when they change their name |
| `online()` | if they're still here |
| `canCheat()` | if they're an operator, or cheats are on |
| `kick("bye")` | throws them out. an error if it's their own world |
| `ping()` | how long it takes to them and back, in milliseconds |
| `tell("hi")` | a chat message only they see |
| `hint("hi")` | short text above the hotbar |
| `title("big", "small")` | big text in the middle of the screen |
| `bar("Wave 3", 0.5, "red")`, `draw("hotbar", 0.5, "blue")` | [bars and text](menus.md#bars-and-text-on-the-screen) that stay |
| `sound("entity.player.levelup")` | a sound only they hear, also [your own](sounds.md) |
| `music("boss.ogg")`, `stopMusic()`, `stopSound("ding.ogg")` | [more about sounds](sounds.md) |
| `open(menu)`, `ask("your name?", run)`, `close()` | [menus and windows](menus.md) |
| `slots("backpack", 27)` | [a place for items](menus.md#a-backpack) |
| `give("torch", 32)` | puts it in their inventory. what doesn't fit lands on the ground |
| `count("torch")` | how many they have |
| `take("torch", 5)` | takes five away. if they have less, it takes nothing and gives you `false` |
| `holding()` | the item in their main hand, `holding().is("stick")` |
| `wearing("iron_helmet")` | if they have that armor on |
| `mine(place)` | mines that block for them with what they're holding, see [mining more than one block](tools-and-armor.md#mining-more-than-one-block) |
| `food()`, `food(20)` | hunger, 0 to 20 |
| `levels()`, `giveXp(50)` | xp levels, and giving points |
| `mode()`, `mode("creative")` | survival, creative, adventure or spectator |
| `sneaking()`, `sprinting()` | what they're doing |
| `place()` | where they are |
| `teleport(place)` | sends them somewhere |
| `data()` | things you saved for them |

everything [mobs can do](worlds.md#mobs), like `health`, `hurt`, `effect` and `push`, works on players too. `game.players()` is everyone who's playing, and `game.tell("hi")` tells all of them. `game.player("Steve")` finds one by name or uuid, or gives you `null`.

```java
game.command("buy_sword", e -> {
    if (e.player().take("emerald", 10)) e.player().give("diamond_sword");
    else e.tell("that's 10 emeralds");
});
```

`give` with an item that doesn't exist turns your mod off, so watch the spelling.

## places

a `Place` is a world, a position and a direction to look in.

```java
game.command("up", e -> e.player().teleport(e.player().place().move(0, 10, 0))).cheats();

game.command("hub", e -> {
    e.player().teleport(new Place("overworld", 0.5, 100, 0.5));
}).cheats();
```

pick a spot with ground under it, 100 is high up. f3 shows where you are.

| | |
|-|-|
| `new Place(world, x, y, z)` | looking south, straight ahead |
| `new Place(world, x, y, z, yaw, pitch)` | with a direction |
| `place.move(x, y, z)` | a new place that far away, the old one doesn't change |
| `place.world()`, `place.x()`, `place.y()`, `place.z()` | the parts |
| `place.yaw()` | 0 is south, 90 west, 180 north, -90 east |
| `place.pitch()` | -90 is straight up, 90 straight down |

worlds are `overworld`, `the_nether` and `the_end`. `place()` gives you the long name, like `minecraft:overworld`. both work.

blocks start at whole numbers, so add `0.5` to x and z to stand in the middle of one.

teleporting works between worlds and there's no fall damage from before the teleport. it doesn't check if the spot is safe. you can land in a wall or in lava.

## saving data

normal variables are gone when the game closes. `data()` isn't.

```java
game.onBlockBreak(e -> {
    Data data = e.player().data();
    int mined = data.number("mined", 0) + 1;
    data.set("mined", mined);
    if (mined % 100 == 0) e.player().tell(mined + " blocks mined");
});
```

there are two kinds:

| | |
|-|-|
| `player.data()` | belongs to one player in one world |
| `game.data()` | belongs to the whole world |
| `game.data(uuid)` | the same as `player.data()`, also when they're not online |

every mod has its own, so names can't clash with other mods.

### what you can save

| type | save | read |
|-|-|-|
| text | `set("title", "king")` | `text("title", "nobody")` |
| whole number | `set("coins", 5)` | `number("coins", 0)` |
| number with decimals | `set("speed", 1.5)` | `decimal("speed", 1)` |
| true or false | `set("pvp", true)` | `yes("pvp", false)` |
| place | `set("home", player.place())` | `place("home", null)` |

the second value when reading is what you get if nothing was saved.

| | |
|-|-|
| `has("coins")` | if something is saved under that name |
| `remove("coins")` | deletes it |
| `names()` | every name that has something saved, in alphabetical order |

items don't go in there, for those there are [slots](menus.md#a-backpack).

there are no lists. use one name per thing instead and go through `names()`:

```java
game.command("note <title> <message:text>", e -> {
    e.player().data().set(e.text("title"), e.text("message"));
});

game.command("notes", e -> {
    Data data = e.player().data();
    for (String title : data.names()) e.tell(title + ": " + data.text(title, ""));
});
```

### reading it as something else

`text` can read numbers and true/false too. `number` cuts the decimals off, 2.9 becomes 2. everything else that doesn't match, like `number` on text, turns the mod off.

### when it's there

only while a world is open. using it in `load`, or in `onStart` when the game starts, is an error.

### where it ends up

`saves/<world>/daggry/<mod id>.json`, normal text you can open. `player.slots` and `game.slots` are in there too:

```json
{
  "00000000-0000-0000-0000-000000000001": {
    "mined": 42
  },
  "world": {
    "spawned": true
  },
  "saved": {
    "at": 24000
  }
}
```

it's written whenever minecraft saves the world: every few minutes, when you pause and when you leave. if the game gets killed you lose what changed since then, same as the world itself. it's in the world folder, so copying the world copies the data. what [blocks](machines.md#saving-things-in-a-block) remember is part of the world itself.

close the world before you edit the file, or your changes get overwritten. if the file can't be read, it's kept as `<mod id>.json.broken-<number>`, the log says so and the mod starts empty.

`saved` in there is when it was written, leave that in.

a `<mod id>.json.new` next to it is from a save that couldn't finish, mostly because something else had the file open. the next start uses it if it's whole and the newer one. if it's older, it's put aside as `<mod id>.json.old-<number>`, and so is a `.json` it replaces. nothing with `.old` in the name is read again, delete it when everything is there.

for a backup, put the whole world back. if you only put the `.json` back, delete the `.json.new` next to it.

## a full example

[HomeMod.java](../examples/HomeMod.java) has `/sethome`, `/home` and `/homes` in about 25 lines.
