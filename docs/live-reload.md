# live reload

save a mod file while the game runs and the new code is in after about a second. you don't have to do anything.

that's for when you're alone in your world. with other people in it, or on a server, you [load it with `/daggry reload`](multiplayer.md#changing-mods-while-people-play).

in a world, the chat tells you how it went. on the title screen, errors show up behind a button in the top left corner.

| chat | |
|-|-|
| `ruby reloaded` | done |
| `ruby reloaded, restart the game for: ruby_sword like` | the code is new, that one thing waits for a restart |
| red text with a file and a line | it has an error, the old version keeps running |

## what changes right away

- all the code in `onUse`, `onBlockBreak`, commands and keys
- commands and recipes, also new and removed ones
- names and pictures
- every number of an item: stack size, damage, durability, food, fuel and so on. items people already have change too
- what a block drops, its xp, and which tool it wants
- what a block does: `every`, `onStep` and the others, `slots`, `power`, `falls`, `slippery`, `bouncy`, `growsOn`. redstone next to a block only sees its new `power` when something there changes
- ores and plants, for chunks that are made from then on
- menus, windows and bars. open ones close, what's in the slots stays [with its letter](menus.md#a-block-with-slots)
- [your own sounds](sounds.md), also changed files
- [settings](settings.md)
- whole new mods, as long as they don't add items, blocks or keys

## what needs a restart

- new items, blocks and keys
- removed ones. they stay until then but don't do anything
- an item's `like`
- a block's `like`, `hardness`, `unbreakable`, `light` and `sound("metal")`. your own sounds don't need one
- a block's `shape`, `states`, `walkThrough`, and adding or removing a `front`
- a picture that gets its first see-through spot, or loses the last one
- adding or removing the level in `tool("pickaxe", "iron")`
- adding or removing `tool` on a block that's `like` something that needs one
- turning a button, pressure plate, door, trapdoor or gate from [wood to not wood](shapes.md#wood-or-not)
- the key a key bind starts on. you don't get a message for this one

minecraft makes its list of items and blocks once, when it starts. that's why.

## what happens to your mod

`load` runs again from the top, in a new copy of your class, and then `onStart` runs again. normal variables and timers start over. [saved data](players-and-saving.md#saving-data) stays.

if you started a thread, the old one keeps running next to the new one. so don't.

a mod that got turned off because of an error is turned on again when you save the file.
