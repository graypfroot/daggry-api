# reference

every method there is. `Thing` means an item or block from your mod, so you can pass the variable instead of a name.

only inside `load`: making items, blocks, recipes, commands and keys, and changing their settings.

## Mod

`@Mod("id")` goes above the class. only `a-z`, `0-9`, `-` and `_`. the class needs a `void load(Game game)` and no constructor with parameters.

## Game

what `load` gives you.

| method | |
|-|-|
| `Item item(String id)` | makes an item, see [items](items.md) |
| `CustomBlock block(String id)` | makes a block and the item for it, see [blocks](blocks.md) |
| `Recipe craft(String or Thing item)` | crafting recipe that makes one |
| `Recipe craft(String or Thing item, int count)` | makes `count`, 1 to 99 |
| `void smelt(String or Thing from, String or Thing to)` | furnace recipe |
| `Command command(String words, run)` | makes a command, `run` gets a `CommandUse` |
| `Key key(String id, String key, run)` | makes a key bind, `run` gets a `KeyUse` |
| `void onStart(run)` | when the game is done loading, and after every live reload |
| `void onBlockBreak(run)` | when a player mines a block, `run` gets a `BlockBreak` |
| `void onBlockPlace(run)` | `run` gets a `BlockPlace` |
| `void onBlockClick(run)` | `run` gets a `BlockClick` |
| `void onMobKill(run)` | `run` gets a `MobKill` |
| `void onMobDeath(run)` | `run` gets a `MobDeath` |
| `void onMobHit(run)` | `run` gets a `MobHit` |
| `void onMobClick(run)` | `run` gets a `MobClick` |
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
| `void tell(String text)` | a chat message to everyone, only while a world is open |
| `void run(String command)` | runs a command as the server, only while a world is open |
| `Data data()` | saved data for the world, only while one is open |
| `void log(String text)` | writes to the log |

## Thing

`Item`, `Block`, `CustomBlock` and `Mob` all have this.

| method | |
|-|-|
| `String id()` | the full id, like `gems:ruby` |
| `boolean is(String id)` | if it's that one. without a prefix it means minecraft's |
| `boolean is(Thing thing)` | if it's that one from your mod |

## Item

| method | |
|-|-|
| `Item name(String name)` | the name players see |
| `Item stackSize(int size)` | 1 to 99, normally 64 |
| `Item texture(String file)` | picture in `mods/<mod id>/`, normally `<item>.png` |
| `Item onUse(run)` | right click, `run` gets an `ItemUse` |

## ItemUse

| method | |
|-|-|
| `Player player()` | who used it |
| `void useUp()` | takes one away |
| `void useUp(int count)` | takes more away |

## Block

any block, also minecraft's own. has `id` and `is` from `Thing`.

## CustomBlock

has everything from `Block`, plus:

| method | |
|-|-|
| `CustomBlock name(String name)` | the name players see |
| `CustomBlock texture(String file)` | one picture for all sides |
| `CustomBlock texture(String top, String sides, String bottom)` | different ones |
| `CustomBlock like(String block)` | copies how one of minecraft's blocks feels |
| `CustomBlock hardness(double hardness)` | 0 or more, normally 1.5 |
| `CustomBlock tool(String tool)` | `pickaxe`, `axe`, `shovel` or `hoe` is faster |
| `CustomBlock tool(String tool, String level)` | needed to drop anything. `wood`, `stone`, `iron` or `diamond` |
| `CustomBlock light(int level)` | 0 to 15 |
| `CustomBlock sound(String sound)` | like `metal` |
| `CustomBlock drops(String or Thing item)` | drops this instead of itself. call it again for more |
| `CustomBlock drops(String or Thing item, int count)` | drops several |
| `CustomBlock onUse(run)` | right click, `run` gets a `BlockUse` |

## BlockUse

| method | |
|-|-|
| `Block block()` | the block |
| `Player player()` | who clicked it |
| `Place place()` | where it is |

## BlockBreak

| method | |
|-|-|
| `Block block()` | the block that was mined |
| `Player player()` | who mined it |
| `Place place()` | where it was |
| `void cancel()` | the block stays |
| `void drop(String or Thing item)` | drops one extra |
| `void drop(String or Thing item, int count)` | drops several extra |

## BlockPlace

| method | |
|-|-|
| `Block block()` | the block |
| `Player player()` | the player |
| `Place place()` | where it is |

## BlockClick

| method | |
|-|-|
| `Block block()` | the block |
| `Player player()` | the player |
| `Place place()` | where it is |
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

## PlayerHurt

| method | |
|-|-|
| `Player player()` | the player |
| `Mob mob()` | who did it, or `null` |
| `String cause()` | minecraft's short name, like `fall` |
| `double damage()` | before armor |
| `void damage(double damage)` | changes it |
| `void cancel()` | stops it |

## PlayerDeath

| method | |
|-|-|
| `Player player()` | the player |
| `Mob mob()` | who did it, or `null` |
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

## KeyUse

| method | |
|-|-|
| `Player player()` | who pressed it |

## Living

players and mobs both have all of this.

| method | |
|-|-|
| `String name()` | their name |
| `World world()` | the world they're in |
| `Place place()` | where they are and where they look |
| `void teleport(Place place)` | sends them there, also to another world |
| `void push(double x, double y, double z)` | a push |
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

## Player

has everything from `Living`, plus:

| method | |
|-|-|
| `void tell(String text)` | a chat message only they see |
| `void hint(String text)` | short text above the hotbar |
| `void title(String text)` | big text |
| `void title(String big, String small)` | big text with small text under it |
| `void sound(String sound)` | a sound only they hear |
| `void give(String or Thing item)` | gives one |
| `void give(String or Thing item, int count)` | gives several, what doesn't fit lands on the ground |
| `int count(String or Thing item)` | how many they have |
| `boolean take(String or Thing item)` | takes one |
| `boolean take(String or Thing item, int count)` | takes several. nothing and `false` if they have less |
| `Thing holding()` | the item in their main hand, air if empty |
| `int food()` | hunger, 0 to 20 |
| `void food(int food)` | sets it |
| `int levels()` | xp levels |
| `void giveXp(int points)` | gives xp points |
| `String mode()` | `survival`, `creative`, `adventure` or `spectator` |
| `void mode(String mode)` | changes it |
| `boolean sneaking()` | if they're sneaking |
| `boolean sprinting()` | if they're sprinting |
| `Data data()` | saved data for this player in this world |

## World

| method | |
|-|-|
| `String name()` | like `minecraft:overworld` |
| `Block block(Place place)` | the block there |
| `void set(Place place, String or Thing block)` | puts a block there |
| `void mine(Place place)` | breaks it with drops |
| `Mob spawn(String mob, Place place)` | spawns it |
| `void drop(Place place, String or Thing item)` | drops one |
| `void drop(Place place, String or Thing item, int count)` | drops several |
| `void explode(Place place, double power)` | tnt is 4 |
| `void explode(Place place, double power, boolean breakBlocks)` | `false` leaves the blocks alone |
| `void lightning(Place place)` | lightning |
| `void sound(Place place, String sound)` | a sound everyone nearby hears |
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
