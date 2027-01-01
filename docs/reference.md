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
| `Data data()` | saved data for the world, only while one is open |
| `void log(String text)` | writes to the log |

## Thing

`Item`, `Block` and `CustomBlock` all have this.

| method | |
|-|-|
| `String id()` | the full id, like `gems:ruby` |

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

any block, also minecraft's own.

| method | |
|-|-|
| `boolean is(String id)` | if it's that block. without a prefix it means minecraft's |
| `boolean is(Thing thing)` | if it's that block from your mod |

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

## BlockBreak

| method | |
|-|-|
| `Block block()` | the block that was mined |
| `Player player()` | who mined it |
| `void drop(String or Thing item)` | drops one extra |
| `void drop(String or Thing item, int count)` | drops several extra |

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

## Player

| method | |
|-|-|
| `String name()` | their name |
| `void tell(String text)` | a chat message only they see |
| `void give(String or Thing item)` | gives one |
| `void give(String or Thing item, int count)` | gives several, what doesn't fit lands on the ground |
| `Place place()` | where they are and where they look |
| `void teleport(Place place)` | sends them there, also to another world |
| `Data data()` | saved data for this player in this world |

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
