# when something breaks

## where to look

**on the title screen.** if a mod has an error there's a button in the top left corner, like `1 mod has an error`. click it to see which file, which line and what's wrong. fix the file and the button goes away by itself.

**in the chat**, while you're in a world. errors show up in red with the file and the line.

**in the log** at `logs/latest.log` in the game directory. lines from the loader start with `[daggry]`.

**in the launcher's output log** for what the loader does before minecraft starts. that part isn't in `latest.log`. turn it on in the launcher settings, it's called something like "open output log when minecraft: java edition starts".

## my mod does nothing

1. is the loader running? the output log should have a line like `[daggry] 3 mods, ready in 900 ms`. if not, check the `-javaagent` bit in the [install steps](getting-started.md#install-it-by-hand)
2. is the file directly in `mods`, and does it end in `.java`? windows likes to hide that it's really `Hello.java.txt`
3. is it the `mods` folder of the right game directory?
4. is there an error button on the title screen?
5. put a `game.log("here")` in the code that should run and look in the log

## it doesn't load

| message | fix |
|-|-|
| `doesn't compile` with lines under it | a java error. start with the first line, the others often go away with it |
| `local variables referenced from a lambda expression must be final or effectively final` | code like `e -> ...` can't change a variable that was made in `load`. make it above `load`, in the class |
| `no class with @Mod in it` | put `@Mod("your-id")` above the class |
| `needs a void load(Game game)` | the method is missing, or spelled differently |
| `mod name "..." can only use a-z, 0-9, - and _` | no capitals and no spaces in the id |
| `there's already a mod called ...` | two files with the same id, probably a copy |
| `item name "..." can only use a-z, 0-9 and _` | same for blocks and keys, and no `-` in these |
| `can only make items inside load` | move that line out of `onUse` or wherever it is |
| `like("shield") doesn't work yet` | [these do](items.md#like) |
| `needs like("iron_pickaxe") or another pickaxe...` | that method only works on tools or armor, so copy one first |
| `can't stack because it has durability` | take out `stackSize` |
| `needs food() or drink(), you can't eat it yet` | `onEat`, `eatTime`, `alwaysEat` and `leftover` are for [food](food.md) |
| `shape has to be one of ...` | [these](shapes.md#all-shapes), all lowercase |
| `can't have ... with shape("...")` | that setting only works for other shapes, the message says which method |
| `needs shape("plant")...for growsOn()` | only [plants](shapes.md#plants) grow on something |
| `has no state called ...` | a typo in `light`, `power` or `state` |
| `has no states` | the block needs `states("off", "on")` first |
| `needs drops() for fortune()` | there's nothing to get more of |
| `height has to be -2048 to 2047, not ...` and others like it | the number is too big or too small, so take one from between |
| `no suitable method found for ore(daggry.api.Item)` | `game.ore` wants the block, not what comes out of it |
| `can't keep anything, its menu has no slot()` | the menu in `slots(menu)` only has buttons, [it needs slots](menus.md#a-block-with-slots) |
| `has the letter x, but no button(), item() or slot() for it` | a letter in the rows of a [menu](menus.md#putting-things-where-you-want) that nothing uses |
| `no suitable method found for button(java.lang.String,...)` | letters go in single quotes, `'s'` |
| `is normally ..., that's not between ...` | the normal value of a [setting](settings.md) has to fit |
| `daggry.api.Setting cannot be converted to int` | read it with `number()`, [here are the others](settings.md#kinds) |
| `cannot find symbol` with `method state` and `CustomBlock`, `no suitable method found for slots(no arguments)` | that's the kind of block, not one in the world. use `e.block()` or `world.block(place)` |
| `cannot find symbol` with `method player()` and `BlockStep` | mobs step on it too. [this is how](machines.md#steps) you get the player |
| `makes 2, but it can't stack` | tools and armor can only be crafted one at a time |
| `this java has no compiler` | the installation uses another java. set it back to the one minecraft comes with |

## your mod got turned off

`ruby broke when ruby:ruby was used, turned it off` means the code threw an error. the lines under it say which line and what was wrong.

that's in singleplayer. [on a server](multiplayer.md#errors-on-a-server) it stays on.

its items and blocks stay, so nothing in the world is lost. only the code stops. fix it and save, it's back on. until then it's also listed on the title screen.

the usual ones:

| message | fix |
|-|-|
| `no item called ruby` or `minecraft:ruby` | you wrote `"ruby"` for your own item. use the variable or `"your-mod:ruby"` |
| `data() and slots() only work while a world is open` | you used it in `load` or `onStart` |
| `that only works while a world is open` | same, with `game.world()`, `game.players()`, `game.tell()` or `game.run()` |
| `count wasn't given` | give a default: `e.number("count", 1)` |
| `/roll [sides:2-1000] has no value called side` | a typo, the name has to match the one in the command |
| `saved value coins isn't a number` | you saved it as something else before. `remove` it or pick a new name |
| `only works in client code`, `only works in server code` | see [two copies](messages.md#two-copies) |
| `can't send "...", there's no client.onReceive for it` or `game.onReceive` | the name in `send` has to match the one in `onReceive` |
| `maybe they have another version`, `maybe it has another version` | that player's file isn't the same as the server's |
| `data() only works on blocks from this mod` | for other blocks save it in `game.data()` |
| `slots() only works on blocks from this mod` | you can't look into minecraft's own chests yet |
| `menu "Shop" has slots, so open(menu, slots) has to say whose they are` | see [a backpack](menus.md#a-backpack) |
| `menu "Shop" has 8 slots, not 27` | the number in `player.slots` has to be how many slots the menu has |
| `menu "Shop" has no slots` | `e.slots()` only works in a menu with `slot` or `output` |
| `these slots have no letters, use at(0)` | letters only work for [a block's slots](menus.md#a-block-with-slots) and for `e.slots()` in a button |
| `window "Hero" has nothing called ...` | the name has to be the one from `input`, `number`, `yes` or `choice` |
| `needs at least one choice for ...`, `the second number can't be smaller` | the list for the [window](menus.md#windows) was empty, or somebody has 0 of it. check that before you open it |
| `window "Hero" has too much text in it` | 1.21.1 and 1.20.1 can't send that much at once. use two |
| `belongs to the player's game`, `belongs to the server` | `client.setting` is for client code and `game.setting` for everything else, [see here](settings.md#on-a-server) |
| `does not have property`, `does not accept` | a wrong word in the brackets of `"oak_stairs[facing=east]"` |
| `no sound called ding` | your own files need the `.ogg`, like `"ding.ogg"`. the others are the ones from `/playsound`, and for a [block](blocks.md#sounds) a name like `stone` or `wood` |
| `no world called ...` | use `overworld`, `the_nether` or `the_end` |
| `NullPointerException` | something was `null`. often a `place("home", null)` that wasn't saved yet |
| `the text of a bar is null, use "" for none`, the same for buttons, titles and windows | the text isn't there. often it's from a map, or from `text("name", null)`. write `text("name", "nobody")` instead |

## it works but something's off

| | |
|-|-|
| purple and black squares | no picture, or it isn't a real png. the log has the path it looked for. a jpg doesn't turn into one when you rename it, open it and save it as png |
| a recipe is missing | the log says `skipped the recipe for ...` and which name is wrong |
| a command is missing | `skipped /...` in the log, something else has that name |
| armor looks like the one you copied | the log says what's wrong with the `wornTexture` picture |
| you look through the world next to a block | its picture has see-through spots and the game wasn't restarted since |
| dark under your glass, only on a server | the picture folder is missing there |
| a plant pops off right away | it can't stand on that, see [growsOn](shapes.md#plants) |
| a machine stands still | nobody is close, or it doesn't have the right `state` |
| no ore anywhere | only [new chunks](ores.md) have it, and never a normal superflat world |
| a plant doesn't show up in the world | it can't stand there, it needs [growsOn](ores.md#plants) |
| a bar on the screen is always empty | `mana / 20` cuts the decimals off, write `mana / 20.0` |
| `there's no ruby/ding.ogg` | the sound isn't in the mod's folder, or it has another name |
| no sound | the log says what's wrong with [the file](sounds.md#the-file) |
| a sound is equally loud everywhere | the file is stereo, save it as mono |
| `ruby.txt line 5: ... using 5` | a value in the [settings](settings.md#what-goes-wrong) doesn't fit, so it uses the normal one |
| a block drops nothing | it needs a better tool, see [tools](blocks.md#tools) |
| the key does nothing | look in controls if it's bound, and on a server if it has the mod |

## a server

| message | fix |
|-|-|
| `a server needs a jdk and not a jre` | install a jdk, java 25 for minecraft 26.4.1 |
| `only the host can use that` | in a world somebody opened, [`/daggry`](multiplayer.md#the-daggry-command) is only for them |
| `this server needs these in your mods folder` | [get those files](multiplayer.md#who-needs-what) from whoever runs the server. if it says yours has an error with `cannot find symbol`, get the newest loader or dagbric |
| `yours is another version` | your file has other items or blocks than the server's, or one of them has another `shape`, `states`, `front` or `walkThrough` |
| `put this in your ruby.txt and restart` | the server has another value there, and it decides [which items there are](settings.md#on-a-server) |
| `this server has another version of ...`, `other settings for ...` | you can play, but pictures or tooltips may be wrong |
| `this server needs the newest daggry-loader or dagbric` | you joined without one or with an old one, or the server is behind [a proxy](multiplayer.md#proxies) |
| `you have a lot more or a lot fewer blocks` | take out mods the server doesn't have |

## minecraft crashed

if minecraft crashes while it's running, you go back to the menu instead of the desktop. the screen says which mod and which line did it, and that mod is turned off. your world gets saved first.

- **open report** opens the full crash report
- **copy report** copies it, for when you want to ask someone
- **title screen** carries on

the reports are in `crash-reports` in the game directory.

`No mod shows up in the error` means none of your mods were in it. it can still be one of them, just not directly.

you get a normal crash if it happens while the game is starting, when it's out of memory, or when it crashes again within five seconds.

## some mods this world uses are missing

you see this when a mod with items or blocks was there the last time you opened the world and isn't now. maybe you removed it, maybe it has an error and didn't load. it also shows up if you never used anything from that mod.

**if you open the world anyway, those blocks turn into air and those items are deleted.** putting the mod back doesn't bring them back. only what was in the [slots](menus.md#a-block-with-slots) of a block isn't lost. it hangs in the air where the block was, doesn't burn and doesn't despawn. at most a few hundred stacks in one chunk, and when you take some, more comes by itself. if the mod is back before that, the blocks that still wait come back, with everything in them.

- cancel, fix the mod or put it back, and everything is still there
- or make the backup it offers and open it
- if you turned them off in a [settings file](settings.md), turn them on again

the loader keeps track of this in `daggry.txt` in the world. if you open the world without the loader, nothing warns you.

## starting over

delete `.daggry` in the game directory while the game is closed. it only has compiled mods in it. it rarely fixes anything, but it can't hurt.
