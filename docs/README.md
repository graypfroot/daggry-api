# daggry docs

how to make minecraft mods with daggry-api. a mod is one `.java` file you drop in a folder. no gradle, no project setup, no json.

```java
import daggry.api.*;

@Mod("lucky-dirt")
class LuckyDirt {
    void load(Game game) {
        game.onBlockBreak(e -> {
            if (!e.block().is("dirt")) return;
            e.drop("diamond");
            e.player().tell("lucky!");
        });
    }
}
```

that's a whole mod. most of the code on these pages is shorter and leaves out the class. put that inside `load`.

## pages

| | |
|-|-|
| [getting started](getting-started.md) | installing the loader, your first mod, editor setup |
| [items](items.md) | new items, pictures, right click |
| [tools, weapons and armor](tools-and-armor.md) | swords, pickaxes, bows, armor sets, hitting |
| [food](food.md) | food, drinks, effects |
| [blocks](blocks.md) | new blocks, tools, drops, light, sounds, glass |
| [stairs, doors, plants and more](shapes.md) | every other shape, flowers, crops |
| [lamps, traps and machines](machines.md) | blocks that react to steps, redstone and time, and remember things |
| [ores and plants in the world](ores.md) | ores in new chunks, fortune, xp, flowers in biomes |
| [menus, chests and windows](menus.md) | shops, chests, machines with slots, windows, bars on the screen |
| [sounds](sounds.md) | your own sounds and music |
| [recipes](recipes.md) | crafting table, furnaces, campfire, smithing table, stonecutter |
| [events](events.md) | when something gets mined, killed, hurt, placed, clicked or said, and timers |
| [mobs and worlds](worlds.md) | spawning, blocks, explosions, weather, effects |
| [commands](commands.md) | your own `/commands` with values |
| [keys](keys.md) | key binds |
| [players and saving](players-and-saving.md) | messages, giving items, teleporting, keeping data |
| [looking, moving and hiding](moving.md) | what someone looks at, moving them, walking mobs, vanish |
| [multiplayer](multiplayer.md) | running a server, who needs which mods, lag |
| [messages](messages.md) | code in the player's game, sending things back and forth, packets |
| [settings](settings.md) | a file where people change things without touching the code |
| [live reload](live-reload.md) | what changes while the game runs and what needs a restart |
| [when something breaks](troubleshooting.md) | error messages, crashes, missing mods |
| [reference](reference.md) | every method on one page |

## examples

whole mods you can copy. put the `.java` file into `mods`, and the folder with its pictures too if it has one. that folder is named like the mod id.

| | |
|-|-|
| [LuckyDirt](../examples/LuckyDirt.java) | the one from above |
| [Boned](../examples/Boned.java) | the chat says something when you kill a skeleton |
| [HomeMod](../examples/HomeMod.java) | `/sethome` and `/home`, saved for every player |
| [PartyMod](../examples/PartyMod.java) | commands with values, and a key |
| [RubyMod](../examples/RubyMod.java) | an item, a block and recipes |
| [RubyGear](../examples/RubyGear.java) | tools and armor, with a bonus for the whole set |
| [Topaz](../examples/Topaz.java) | ores in new chunks, in three kinds of stone, and a flower |
| [Smasher](../examples/Smasher.java) | a hammer that mines 3x3, and a scythe that heals |
| [Timber](../examples/Timber.java) | whole trees fall, with settings for it |
| [Garden](../examples/Garden.java) | plants, a crop and a bush with berries |
| [Crusher](../examples/Crusher.java) | a machine that remembers what's in it |
| [Storage](../examples/Storage.java) | a crate, a backpack and a machine you can open |
| [Shop](../examples/Shop.java) | menus that open each other, with pages |
| [Mana](../examples/Mana.java) | a wand with a bar on the screen and a window to pick the spell |
| [Bells](../examples/Bells.java) | your own sound, high and low |
| [TagMod](../examples/TagMod.java) | a game of tag, with code that runs in the player's game |

## what works right now

- minecraft java edition 26.4.1. with [dagbric](https://github.com/graypfroot/dagbric) also 1.21.1 and 1.20.1, with [a few differences](https://github.com/graypfroot/dagbric#older-versions)
- singleplayer, lan worlds and [servers](multiplayer.md)
- fabric, forge and neoforge mods don't run on it. for fabric mods there's [dagbric](https://github.com/graypfroot/dagbric)

## what it can't do yet

- your own kinds of mobs, enchantments
- trees, biomes, buildings and worlds
- drawing wherever you want on the screen
- shields, crossbows, tridents, and things you throw
- blocks with your own 3d shape, like chairs and tables
- looking into minecraft's own chests
- liquids, flower pots, double chests
- taking out minecraft's own recipes
- mods as `.jar` files, or one mod split over several `.java` files

some of that you can still do by [using minecraft's own code](events.md#using-minecrafts-own-code).
