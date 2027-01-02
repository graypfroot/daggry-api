# daggry-api

make minecraft mods in one `.java` file. no gradle, no project setup, no json. save the file while the game runs and it's in.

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

**Looking for compatibility with fabric mods?** check out [dagbric](https://github.com/graypfroot/dagbric).

items, tools, armor, food, blocks, ores, machines, menus, sounds, recipes, commands, keys, events, mobs, timers, settings and saving data work, in singleplayer and [on servers](docs/multiplayer.md). java edition 26.4.1, or 1.21.1 and 1.20.1 with dagbric. it's early, stuff will change.

- [docs](docs/README.md), start here
- [examples](examples)
- [daggry-loader](https://github.com/graypfroot/daggry-loader), you need this to run mods

Not an official Minecraft product. Not approved by or associated with Mojang or Microsoft.
