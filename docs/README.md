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

that's a whole mod.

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
| [recipes](recipes.md) | crafting table, furnaces, campfire, smithing table, stonecutter |
| [events](events.md) | when something gets mined, killed, hurt, placed, clicked or said, and timers |
| [mobs and worlds](worlds.md) | spawning, blocks, explosions, weather, effects |
| [commands](commands.md) | your own `/commands` with values |
| [keys](keys.md) | key binds |
| [players and saving](players-and-saving.md) | messages, giving items, teleporting, keeping data |
| [looking, moving and hiding](moving.md) | what someone looks at, moving them, walking mobs, vanish |
| [multiplayer](multiplayer.md) | running a server, who needs which mods, lag |
| [messages](messages.md) | code in the player's game, sending things back and forth, packets |
| [live reload](live-reload.md) | what changes while the game runs and what needs a restart |
| [when something breaks](troubleshooting.md) | error messages, crashes, missing mods |
| [reference](reference.md) | every method on one page |

full mods you can copy are in [examples](../examples).

## what works right now

- minecraft java edition 26.4.1. with [dagbric](https://github.com/graypfroot/dagbric) also 1.21.1 and 1.20.1, with [a few differences](https://github.com/graypfroot/dagbric#older-versions)
- singleplayer, lan worlds and [servers](multiplayer.md)
- fabric, forge and neoforge mods don't run on it. for fabric mods there's [dagbric](https://github.com/graypfroot/dagbric)

## what it can't do yet

- your own kinds of mobs, screens, ore and world generation, enchantments
- shields, crossbows, tridents, and things you throw
- blocks with your own 3d shape, like chairs and tables
- chests and other blocks with slots, liquids, flower pots
- taking out minecraft's own recipes
- mods as `.jar` files, or one mod split over several `.java` files

some of that you can still do by [using minecraft's own code](events.md#using-minecrafts-own-code).
