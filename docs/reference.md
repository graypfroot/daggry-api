# reference

every method there is. `Thing` means an item or block from your mod, so you can pass the variable instead of a name.

only inside `load`: making items, blocks, ores, plants, settings, recipes, commands and keys, and changing them. also `subtitle`, `onReceive`, `onPacket` and `client.onTick`. menus and windows can be made everywhere.

## Mod

`@Mod("id")` goes above the class. only `a-z`, `0-9`, `-` and `_`. the class needs a `void load(Game game)` and no constructor with parameters.

## Game

what `load` gives you.

| method | |
|-|-|
| `Item item(String id)` | makes an item, see [items](items.md) |
| `CustomBlock block(String id)` | makes a block and the item for it, see [blocks](blocks.md) |
| `Ore ore(String or Block block)` | puts a block in the ground, see [ores](ores.md) |
| `Plant plant(String or Block block)` | lets a block grow in the world, see [plants](ores.md#plants) |
| `Menu menu(String title, String... rows)` | makes a menu, see [menus](menus.md) |
| `Window window(String title)` | makes a window, see [windows](menus.md#windows) |
| `Setting setting(String name, normal)` | `true` or `false`, an `int`, a `double` or text, see [settings](settings.md) |
| `void subtitle(String sound, String text)` | the subtitle of one of your sounds |
| `Recipe craft(String or Thing item)` | crafting recipe that makes one |
| `Recipe craft(String or Thing item, int count)` | makes `count`, 1 to 99 |
| `void smelt(String or Thing from, String or Thing to)` | furnace and blast furnace |
| `void cook(String or Thing from, String or Thing to)` | furnace, smoker and campfire |
| `Recipe smith(String or Thing item)` | smithing table, needs `from` twice |
| `Recipe cut(String or Thing item)` | stonecutter, needs `from` once |
| `Recipe cut(String or Thing item, int count)` | makes `count` |
| `Command command(String words, run)` | makes a command, `run` gets a `CommandUse` |
| `Key key(String id, String key, run)` | makes a key bind, `run` gets a `KeyUse` |
| `Client client()` | the part that runs in the player's game, see [messages](messages.md) |
| `void onReceive(String message, run)` | when a player's game sends that message, `run` gets a `Message` |
| `void onPacket(String name, run)` | `run` gets a `Packet` |
| `void onStart(run)` | when the game is done loading, and after every reload |
| `void onOpen(run)` | when a world was opened, and after a reload while one is open |
| `void onClose(run)` | before a world closes |
| `void onBlockBreak(run)` | when a player mines a block, `run` gets a `BlockBreak` |
| `void onBlockPlace(run)` | `run` gets a `BlockPlace` |
| `void onBlockClick(run)` | `run` gets a `BlockClick` |
| `void onMobKill(run)` | `run` gets a `MobKill` |
| `void onMobDeath(run)` | `run` gets a `MobDeath` |
| `void onMobHit(run)` | `run` gets a `MobHit` |
| `void onMobClick(run)` | `run` gets a `MobClick` |
| `void onPlayerClick(run)` | `run` gets a `PlayerClick` |
| `void onPlayerMove(run)` | `run` gets a `PlayerMove` |
| `void onPlayerHurt(run)` | `run` gets a `PlayerHurt` |
| `void onPlayerDeath(run)` | `run` gets a `PlayerDeath` |
| `void onJoin(run)` | `run` gets a `PlayerEvent` |
| `void onLeave(run)` | `run` gets a `PlayerEvent` |
| `void onRespawn(run)` | `run` gets a `PlayerEvent` |
| `void onChat(run)` | `run` gets a `Chat` |
| `void onTick(run)` | 20 times a second |
| `Task after(double seconds, run)` | runs once, later |
| `Task every(double seconds, run)` | runs again and again |
| `World world(String name)` | a world by name, only while one is open |
| `List<Player> players()` | everyone who's playing, only while a world is open |
| `Player player(String nameOrUuid)` | that player, or `null` if they aren't here |
| `void tell(String text)` | a chat message to everyone, only while a world is open |
| `void send(String message, values...)` | a message to everyone's game |
| `void run(String command)` | runs a command as the server, only while a world is open |
| `Data data()` | saved data for the world, only while one is open |
| `Data data(String uuid)` | saved data for a player, also if they're not here |
| `Slots slots(String name, int size)` | slots that belong to the world, 1 to 54 |
| `void log(String text)` | writes to the log |

## Thing

`Item`, `Block`, `CustomBlock` and `Mob` all have this.

| method | |
|-|-|
| `String id()` | the full id, like `gems:ruby` |
| `boolean is(String id)` | if it's that one. without a prefix it means minecraft's. `"#logs"` is a [group](blocks.md#is-it-my-block) |
| `boolean is(Thing thing)` | if it's that one from your mod |

## Item

| method | |
|-|-|
| `Item name(String name)` | the name players see |
| `Item stackSize(int size)` | 1 to 99, normally 64 |
| `Item texture(String file)` | picture in `mods/<mod id>/`, normally `<item>.png` |
| `Item lore(String... lines)` | gray lines under the name |
| `Item glint()` | shines like it's enchanted |
| `Item fireproof()` | doesn't burn in lava |
| `Item fuel(double items)` | how many items one smelts, 0 to 160 |
| `Item like(String item)` | copies one of minecraft's items |
| `Item onUse(run)` | right click, `run` gets an `ItemUse` |
| `Item onHit(run)` | when someone gets hit with it, `run` gets an `ItemHit` |

[tools, weapons and armor](tools-and-armor.md):

| method | |
|-|-|
| `Item durability(int uses)` | uses until it breaks, 0 to 1000000. `0` never breaks |
| `Item repairWith(String or Thing item)` | what repairs it, tags like `#planks` work too |
| `Item enchanting(int level)` | 1 to 100 |
| `Item miningSpeed(double speed)` | 1 to 10000 |
| `Item damage(double damage)` | 0 to 2048, as the tooltip shows it |
| `Item attackSpeed(double speed)` | 0.1 to 1024, as the tooltip shows it |
| `Item armor(int points)` | 0 to 30, as the tooltip shows it |
| `Item wornTexture(String file)` | picture on the body, 64x32 |

[food](food.md):

| method | |
|-|-|
| `Item food(int hunger)` | 0 to 20 |
| `Item food(int hunger, double saturation)` | both 0 to 20 |
| `Item drink()` | drinking instead of eating |
| `Item alwaysEat()` | also when they're not hungry |
| `Item eatTime(double seconds)` | 0.05 to 60, normally 1.6 |
| `Item leftover(String or Thing item)` | what you get back |
| `Item onEat(run)` | after eating or drinking, `run` gets an `ItemUse` |

## ItemUse

| method | |
|-|-|
| `Player player()` | who used it |
| `void useUp()` | takes one away, or one use if it has durability |
| `void useUp(int count)` | takes more away |
| `void cooldown(double seconds)` | they can't use this item for that long |

## ItemHit

| method | |
|-|-|
| `Player player()` | who hit |
| `Living target()` | who gets hit, a `Mob` or a `Player` |
| `double damage()` | the damage, before armor |
| `void damage(double damage)` | changes it |
| `void cancel()` | no damage |

## Block

any kind of block, also minecraft's own. has `id` and `is` from `Thing`.

## CustomBlock

has everything from `Block`, plus:

| method | |
|-|-|
| `CustomBlock name(String name)` | the name players see |
| `CustomBlock texture(String file)` | one picture for all sides |
| `CustomBlock texture(String top, String sides, String bottom)` | different ones |
| `CustomBlock front(String file)` | a front that looks at whoever places it |
| `CustomBlock shape(String shape)` | [another shape](shapes.md#all-shapes) |
| `CustomBlock like(String or Block block)` | copies how a block feels, minecraft's or your own |
| `CustomBlock hardness(double hardness)` | 0 or more, normally 1.5 |
| `CustomBlock unbreakable()` | can't be mined or blown up |
| `CustomBlock tool(String tool)` | `pickaxe`, `axe`, `shovel` or `hoe` is faster |
| `CustomBlock tool(String tool, String level)` | needed to drop anything. `wood`, `stone`, `iron` or `diamond` |
| `CustomBlock light(int level)` | 0 to 15 |
| `CustomBlock sound(String sound)` | like `metal`, or your own `ding.ogg` |
| `CustomBlock sound(String when, String sound)` | `break`, `place`, `step`, `hit` or `fall` |
| `CustomBlock drops(String or Thing item)` | drops this instead of itself. call it again for more |
| `CustomBlock drops(String or Thing item, int count)` | drops several. on 1.20.1 a full stack at most |
| `CustomBlock drops(String or Thing item, int least, int most)` | drops a random number, 0 to 99 |
| `CustomBlock silkTouch()` | only drops itself with silk touch |
| `CustomBlock fortune()` | more drops with fortune |
| `CustomBlock xp(int points)` | xp when it's mined, 0 to 1000 |
| `CustomBlock xp(int least, int most)` | a random number of them |
| `CustomBlock fuel(double items)` | how many items one smelts, 0 to 160 |
| `CustomBlock falls()` | falls like sand |
| `CustomBlock slippery()` | like ice |
| `CustomBlock bouncy()` | like slime |
| `CustomBlock walkThrough()` | looks solid but isn't |
| `CustomBlock growsOn(String... blocks)` | what a plant can stand on, groups like `#sand` work too |
| `CustomBlock growsOn(Block block)` | the same with one of your own |

[lamps, traps and machines](machines.md):

| method | |
|-|-|
| `CustomBlock states(String... names)` | 2 to 16 states it can switch between, the first is how it starts |
| `CustomBlock light(String state, int level)` | light of one state |
| `CustomBlock power(int level)` | gives redstone power, 0 to 15 |
| `CustomBlock power(String state, int level)` | power of one state |
| `CustomBlock slots(int size)` | a chest with 1 to 54 slots |
| `CustomBlock slots(Menu menu)` | a machine with the slots of that menu |
| `CustomBlock onUse(run)` | right click, `run` gets a `BlockUse` |
| `CustomBlock onPlace(run)` | a player places it, `run` gets a `BlockPlace` |
| `CustomBlock onRemove(run)` | it's gone, no matter how, `run` gets a `BlockEvent` |
| `CustomBlock onStep(run)` | someone steps on it or into it, `run` gets a `BlockStep` |
| `CustomBlock onStep(double seconds, run)` | the same, and again while they stay |
| `CustomBlock onPower(run)` | redstone power on or off, `run` gets a `BlockEvent` |
| `CustomBlock every(double seconds, run)` | again and again for each placed one, `run` gets a `BlockEvent` |

## Ore

see [ores](ores.md).

| method | |
|-|-|
| `Ore like(String ore)` | the same places as one of minecraft's |
| `Ore size(int blocks)` | blocks in a vein, 1 to 600 |
| `Ore perChunk(double veins)` | 0 to 256 |
| `Ore height(int lowest, int highest)` | from where to where, -2048 to 2047 |
| `Ore height(int lowest, int highest, int most)` | with the most at one height |
| `Ore in(String... where)` | biomes, groups of biomes or worlds |
| `Ore deepslate(String or Block block)` | the block for deepslate |
| `Ore replaces(String... blocks)` | what it can replace, groups like `#dirt` work too |
| `Ore replaces(Block block)` | the same with one of your own |

## Plant

see [plants](ores.md#plants).

| method | |
|-|-|
| `Plant size(int plants)` | how many together, 1 to 64 |
| `Plant perChunk(double patches)` | 0 to 256 |
| `Plant height(int lowest, int highest)` | on floors between these heights, not only on the surface. -2048 to 2047 |
| `Plant in(String... where)` | biomes, groups of biomes or worlds |

## Setting

see [settings](settings.md).

| method | |
|-|-|
| `Setting about(String text)` | a line above it in the file |
| `Setting between(double least, double most)` | for numbers |
| `Setting choices(String... choices)` | for text, only these |
| `boolean yes()` | on or off |
| `int number()` | a whole number |
| `double decimal()` | a number |
| `String text()` | text. works for all kinds |
| `List<String> list()` | text with commas, split up |

## Menu

see [menus](menus.md).

| method | |
|-|-|
| `Menu button(String or Thing item, String text, run)` | the next free place, `run` gets a `MenuClick` |
| `Menu button(char letter, String or Thing item, String text, run)` | where that letter is |
| `Menu item(char letter, String or Thing item, String text)` | a picture that does nothing |
| `Menu slot(char letter, String... only)` | real slots, for everything or only for these |
| `Menu slot(char letter, Thing only)` | the same with one of your own |
| `Menu output(char letter)` | slots people can only take from |

## MenuClick

| method | |
|-|-|
| `Player player()` | who clicked |
| `boolean right()` | right click |
| `boolean shift()` | with shift |
| `Slots slots()` | the slots of the menu |

## Slots

from `e.block().slots()`, `e.slots()` in a menu, `player.slots` and `game.slots`. a block keeps its things by letter when you change the drawing, the other two [only grow at the end](menus.md#a-backpack).

| method | |
|-|-|
| `int size()` | how many |
| `Slots at(char letter)` | only the ones with that letter in the menu, for blocks and in clicks |
| `Slots at(int slot)` | only one, the first is 0 |
| `Thing item()` | the first thing in there, air if it's empty |
| `int count()` | how many things |
| `int count(String or Thing item)` | how many of that one |
| `boolean give(String or Thing item)` | puts one in |
| `boolean give(String or Thing item, int count)` | puts several in. nothing and `false` if they don't fit |
| `boolean take(String or Thing item)` | takes one out |
| `boolean take(String or Thing item, int count)` | takes several out. nothing and `false` if there are less |
| `void clear()` | empties them |

## Window

see [windows](menus.md#windows).

| method | |
|-|-|
| `Window text(String text)` | some text |
| `Window item(String or Thing item, String text)` | an item with text |
| `Window input(String name, String now)` | a text field |
| `Window number(String name, int least, int most, int now)` | a slider. `most` can't be smaller than `least` |
| `Window yes(String name, boolean now)` | a switch |
| `Window choice(String name, String... choices)` | one of these, starts with the first. none at all is an error |
| `Window button(String text, run)` | `run` gets a `WindowUse` |

## WindowUse

| method | |
|-|-|
| `Player player()` | who pressed the button |
| `String text(String name)` | an `input` or `choice`. [this is how](menus.md#windows) you get a number out of it |
| `int number(String name)` | a `number` |
| `boolean yes(String name)` | a `yes` |
| `double decimal(String name)` | the same as `number` |
| `boolean has(String name)` | always `true`. a name the window doesn't have is an error |

## PlacedBlock

one block in a world. you get it from events, `world.block` and `look.block`. has `id` and `is` from `Thing`, and `is` also takes `"oak_door[open=true]"`.

| method | |
|-|-|
| `String state()` | the state it's in, empty if it has none |
| `void state(String state)` | changes it, only for your own blocks |
| `boolean powered()` | if it gets redstone power |
| `Data data()` | what you saved in it, only for your own blocks |
| `Slots slots()` | what's in its slots, only for your own blocks with `slots` |

## BlockEvent

every event with a block has these.

| method | |
|-|-|
| `PlacedBlock block()` | the block |
| `Place place()` | where it is |
| `World world()` | the world it's in |

## BlockUse

has everything from `BlockEvent`, plus:

| method | |
|-|-|
| `Player player()` | who clicked it |

## BlockStep

has everything from `BlockEvent`, plus:

| method | |
|-|-|
| `Living living()` | who stepped on it, a `Mob` or a `Player` |

## BlockBreak

has everything from `BlockEvent`, plus:

| method | |
|-|-|
| `Player player()` | who mined it |
| `void cancel()` | the block stays |
| `void drop(String or Thing item)` | drops one extra |
| `void drop(String or Thing item, int count)` | drops several extra |

## BlockPlace

has everything from `BlockEvent`, plus:

| method | |
|-|-|
| `Player player()` | the player |

## BlockClick

has everything from `BlockEvent`, plus:

| method | |
|-|-|
| `Player player()` | the player |
| `void cancel()` | stops it |

## MobKill

| method | |
|-|-|
| `Mob mob()` | the mob |
| `Player player()` | who killed it |
| `String cause()` | minecraft's short name, like `fall` |
| `void drop(String or Thing item)` | drops one extra |
| `void drop(String or Thing item, int count)` | drops several extra |

## MobDeath

| method | |
|-|-|
| `Mob mob()` | the mob |
| `String cause()` | minecraft's short name, like `fall` |
| `void drop(String or Thing item)` | drops one extra |
| `void drop(String or Thing item, int count)` | drops several extra |

## MobHit

| method | |
|-|-|
| `Mob mob()` | the mob |
| `Player player()` | the player |
| `double damage()` | before armor |
| `void damage(double damage)` | changes it |
| `void cancel()` | stops it |

## MobClick

| method | |
|-|-|
| `Mob mob()` | the mob |
| `Player player()` | the player |
| `void cancel()` | stops it |

## PlayerClick

| method | |
|-|-|
| `Player player()` | who clicked |
| `Player other()` | who got clicked |
| `void cancel()` | stops it |

## PlayerMove

| method | |
|-|-|
| `Player player()` | the player |
| `Place from()` | where they were |
| `Place to()` | where they are now |
| `void cancel()` | puts them back |

## PlayerHurt

| method | |
|-|-|
| `Player player()` | the player |
| `Mob mob()` | the mob that did it, or `null` |
| `Player by()` | the player who did it, or `null` |
| `String cause()` | minecraft's short name, like `fall` |
| `double damage()` | before armor |
| `void damage(double damage)` | changes it |
| `void cancel()` | stops it |

## PlayerDeath

| method | |
|-|-|
| `Player player()` | the player |
| `Mob mob()` | the mob that did it, or `null` |
| `Player by()` | the player who did it, or `null` |
| `String cause()` | minecraft's short name, like `fall` |

## PlayerEvent

for joining, leaving and respawning.

| method | |
|-|-|
| `Player player()` | the player |

## Chat

| method | |
|-|-|
| `Player player()` | the player |
| `String text()` | what they said |
| `void cancel()` | stops it |

## Task

| method | |
|-|-|
| `void stop()` | stops the timer |

## Recipe

| method | |
|-|-|
| `Recipe shape(String... rows)` | 1 to 3 rows, 1 to 3 letters each |
| `Recipe with(char letter, String or Thing item)` | what a letter in the shape is |
| `Recipe from(String or Thing item)` | one ingredient, no shape |
| `Recipe from(String or Thing item, int count)` | several slots of it |

ingredients can be tags: `"#planks"`.

## Command

| method | |
|-|-|
| `Command cheats()` | only where cheats are allowed |

## CommandUse

| method | |
|-|-|
| `Player player()` | who ran it. if it wasn't a player the command stops there with a message |
| `void tell(String text)` | answers whoever ran it |
| `boolean has(String name)` | if an optional value was typed |
| `String text(String name)` | a `word`, `text` or `item` value |
| `int number(String name)` | a `number` or range value |
| `double decimal(String name)` | a `decimal`, `number` or range value |
| `Player player(String name)` | a `player` value |
| `text`, `number`, `decimal`, `player` with a second value | the second one is used if it wasn't typed |

types for values: `word`, `text`, `number`, `decimal`, `player`, `item`, or a range like `1-64`. see [commands](commands.md#types).

## Key

| method | |
|-|-|
| `Key name(String name)` | the name in the controls screen |
| `Key cheats()` | only for players who can use cheats |

## KeyUse

| method | |
|-|-|
| `Player player()` | who pressed it |

## Client

from `game.client()`. only works in client code, see [messages](messages.md).

| method | |
|-|-|
| `void onReceive(String message, run)` | when the server sends that message, `run` gets a `ClientMessage` |
| `void onTick(run)` | 20 times a second while in a world |
| `void send(String message, values...)` | a message to the server |
| `boolean canSend()` | if the server has this mod |
| `String name()` | the player's name |
| `Place place()` | where they are |
| `int ping()` | in milliseconds |
| `void tell(String text)` | a chat message |
| `void hint(String text)` | short text above the hotbar |
| `void title(String text)` | big text |
| `void title(String big, String small)` | big text with small text under it |
| `void draw(String where, String text)` | text on the screen, `""` takes it away |
| `void draw(String where, double part, String color)` | a bar on the screen |
| `void sound(String sound)` | a sound |
| `void sound(String sound, double volume, double pitch)` | volume 0 to 100, pitch 0.5 to 2 |
| `Setting setting(String name, normal)` | a setting of this player, only inside `load` |

## Message and ClientMessage

| method | |
|-|-|
| `Player player()` | who sent it, only in `Message` |
| `boolean has(String name)` | if an optional value was sent |
| `String text(String name)` | a `word`, `text` or `item` value |
| `int number(String name)` | a `number` or range value |
| `double decimal(String name)` | a `decimal`, `number` or range value |
| `boolean yes(String name)` | a `yes` value |
| `Place place(String name)` | a `place` value |
| `Player player(String name)` | a `player` value, only in `Message`. use `text` for the name in a `ClientMessage` |
| all of them with a second value | the second one is used if it wasn't sent |

## Packet

has `id` and `is` from `Thing`, plus:

| method | |
|-|-|
| `Player player()` | whose connection it is |
| `boolean fromPlayer()` | if the player sent it |
| `Object raw()` | minecraft's own object |
| `void cancel()` | it doesn't arrive |

## Look

| method | |
|-|-|
| `Place hit()` | the exact spot, or the end if there was nothing |
| `Place place()` | where the block, mob or player is |
| `PlacedBlock block()` | the block, or air |
| `Living living()` | the mob or player, or `null` |
| `Mob mob()` | the mob, or `null` |
| `Player player()` | the player, or `null` |

## Living

players and mobs both have all of this.

| method | |
|-|-|
| `String name()` | their name |
| `World world()` | the world they're in |
| `Place place()` | where they are and where they look |
| `void teleport(Place place)` | sends them there, also to another world |
| `void push(double x, double y, double z)` | a push |
| `boolean move(double x, double y, double z)` | a step that stops at walls, `false` if it did |
| `Place eyes()` | where their eyes are and where they look |
| `Look look(double distance)` | what they look at, up to 128 blocks |
| `double speed()` | blocks a second |
| `boolean grounded()` | if they stand on something |
| `boolean fits(Place place)` | if they fit there |
| `Place predict(double seconds)` | where they'll be, up to 5 seconds |
| `List<Player> seenBy()` | who has them on their screen |
| `void hide()` | hides them from everyone |
| `void show()` | shows them again |
| `boolean hidden()` | if this mod hides them from everyone |
| `void hideFrom(Player player)` | hides them from one player |
| `void showTo(Player player)` | shows them to one player |
| `double health()` | 2 is one heart |
| `void health(double health)` | sets it |
| `double maxHealth()` | the most they can have |
| `void heal(double health)` | gives some back |
| `void hurt(double damage)` | damage that ignores armor |
| `void hurt(double damage, Player by)` | damage that counts as done by a player |
| `void kill()` | dead |
| `void burn(int seconds)` | on fire, 0 puts it out |
| `void effect(String effect, int seconds)` | an effect at level 1 |
| `void effect(String effect, int seconds, int level)` | level 1 to 256 |
| `void clearEffects()` | removes all effects |

## Mob

has everything from `Living` and `Thing`, plus:

| method | |
|-|-|
| `void name(String name)` | gives it a name tag |
| `void remove()` | gone without dying |
| `boolean walkTo(Place place)` | walks there, `false` if it can't get there |
| `boolean walkTo(Place place, double speed)` | 1 is its normal speed |

## Player

has everything from `Living`, plus:

| method | |
|-|-|
| `String uuid()` | an id that never changes |
| `boolean online()` | if they're still here |
| `boolean canCheat()` | if they can use cheats |
| `void kick(String why)` | throws them out, an error if it's their own world |
| `int ping()` | in milliseconds |
| `Place saw(Living other)` | where the other one was on their screen |
| `boolean canSend()` | if they have this mod |
| `void send(String message, values...)` | a message to their game |
| `void tell(String text)` | a chat message only they see |
| `void hint(String text)` | short text above the hotbar. an open menu hides it, and `title` too |
| `void title(String text)` | big text |
| `void title(String big, String small)` | big text with small text under it |
| `void bar(String text, double part, String color)` | a bar at the top, `part` is 0 to 1 |
| `void hideBar()` | that one is gone |
| `void draw(String where, String text)` | text in a corner or above the hotbar, `""` takes it away |
| `void draw(String where, double part, String color)` | a bar there |
| `void sound(String sound)` | a sound only they hear |
| `void sound(String sound, double volume, double pitch)` | volume 0 to 100, pitch 0.5 to 2 |
| `void stopSound(String sound)` | stops it |
| `void music(String sound)` | again and again instead of minecraft's music, only with daggry |
| `void stopMusic()` | stops that |
| `void open(Menu menu)` | opens a menu without slots |
| `void open(Menu menu, Slots slots)` | opens a menu with these slots |
| `void open(String title, Slots slots)` | opens them like a chest |
| `boolean open(Window window)` | `false` if they can't see windows |
| `boolean ask(String question, run)` | a window with one text field, `run` gets the text |
| `void close()` | closes the menu, window or chest they have open |
| `void give(String or Thing item)` | gives one |
| `void give(String or Thing item, int count)` | gives several, what doesn't fit lands on the ground |
| `int count(String or Thing item)` | how many they have |
| `boolean take(String or Thing item)` | takes one |
| `boolean take(String or Thing item, int count)` | takes several. nothing and `false` if they have less |
| `Thing holding()` | the item in their main hand, air if empty |
| `boolean wearing(String or Thing item)` | if they have that armor on |
| `boolean mine(Place place)` | mines that block for them, `false` if it didn't work |
| `int food()` | hunger, 0 to 20 |
| `void food(int food)` | sets it |
| `int levels()` | xp levels |
| `void giveXp(int points)` | gives xp points |
| `String mode()` | `survival`, `creative`, `adventure` or `spectator` |
| `void mode(String mode)` | changes it |
| `boolean sneaking()` | if they're sneaking |
| `boolean sprinting()` | if they're sprinting |
| `Data data()` | saved data for this player in this world |
| `Slots slots(String name, int size)` | slots of this player in this world, 1 to 54 |

## World

| method | |
|-|-|
| `String name()` | like `minecraft:overworld` |
| `PlacedBlock block(Place place)` | the block there |
| `Look look(Place from, double distance)` | what's in the direction of the place |
| `void set(Place place, String or Thing block)` | puts a block there, `"oak_stairs[facing=east]"` works too |
| `void mine(Place place)` | breaks it with drops |
| `Mob spawn(String mob, Place place)` | spawns it |
| `void drop(Place place, String or Thing item)` | drops one |
| `void drop(Place place, String or Thing item, int count)` | drops several |
| `void explode(Place place, double power)` | tnt is 4 |
| `void explode(Place place, double power, boolean breakBlocks)` | `false` leaves the blocks alone |
| `void lightning(Place place)` | lightning |
| `void sound(Place place, String sound)` | a sound everyone nearby hears |
| `void sound(Place place, String sound, double volume, double pitch)` | volume 0 to 100, pitch 0.5 to 2 |
| `void particles(Place place, String particle, int count)` | particles |
| `List<Player> players()` | players in this world |
| `List<Mob> mobs()` | all loaded mobs |
| `List<Mob> mobs(Place near, double distance)` | the ones close to a place |
| `int time()` | 0 to 23999 |
| `void time(int time)` | sets it |
| `boolean raining()` | if it's raining |
| `void rain(boolean rain)` | starts or stops it |

## Place

| | |
|-|-|
| `new Place(String world, double x, double y, double z)` | looking south |
| `new Place(String world, double x, double y, double z, float yaw, float pitch)` | with a direction |
| `world()`, `x()`, `y()`, `z()`, `yaw()`, `pitch()` | the parts |
| `Place move(double x, double y, double z)` | a new place that far away |
| `Place ahead(double distance)` | a new place in the direction it looks |
| `double distance(Place other)` | how far apart they are |

## Data

| method | |
|-|-|
| `void set(String name, value)` | saves text, an `int`, a `double`, a `boolean` or a `Place` |
| `String text(String name, String otherwise)` | reads text |
| `int number(String name, int otherwise)` | reads a whole number |
| `double decimal(String name, double otherwise)` | reads a number |
| `boolean yes(String name, boolean otherwise)` | reads true or false |
| `Place place(String name, Place otherwise)` | reads a place |
| `boolean has(String name)` | if it's saved |
| `void remove(String name)` | deletes it |
| `Set<String> names()` | every saved name, in alphabetical order |

`otherwise` is what you get when nothing is saved under that name.
