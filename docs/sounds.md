# sounds

put `ding.ogg` into `mods/bells/`, next to your pictures, and use its name:

```java
import daggry.api.*;

@Mod("bells")
class Bells {
    void load(Game game) {
        game.command("ding", e -> e.player().sound("ding.ogg"));
    }
}
```

type `/ding`. no file yet? take [this one](../examples/bells/ding.ogg).

names that end in `.ogg` are your own files. the others are minecraft's, the ones from `/playsound`. both work everywhere, only a [block](#blocks) is a bit different:

| | |
|-|-|
| `player.sound("ding.ogg")` | only they hear it |
| `world.sound(place, "ding.ogg")` | everyone nearby hears it |
| `world.sound(place, "ding.ogg", 2, 0.8)` | with volume and pitch. the one on players can do that too |
| `player.stopSound("ding.ogg")` | stops it for them |
| `player.music("boss.ogg")` | plays again and again instead of minecraft's music |
| `player.stopMusic()` | stops that |

- **volume** is 0 to 100. 1 can be heard 16 blocks away, 4 is 64 blocks. above 1 it doesn't get louder, only further. below 1 it's quieter
- **pitch** is 0.5 to 2. 2 is twice as fast and high
- `ding_0.ogg`, `ding_1.ogg` and so on without a `ding.ogg`: `"ding.ogg"` plays a random one
- folders work, `"bells/ding.ogg"`

music also stops when the mod is loaded again or the player leaves. only one can play at a time, so `stopMusic` also ends the one of another mod.

## blocks

```java
CustomBlock bell = game.block("big_bell").like("gold_block").sound("ding.ogg").sound("step", "creak.ogg");

bell.onUse(e -> e.world().sound(e.place(), "ding.ogg"));
```

| | |
|-|-|
| `sound("ding.ogg")` | when it's placed and broken |
| `sound("step", "creak.ogg")` | one of its sounds: `break`, `place`, `step`, `hit` or `fall` |

`hit` is while someone mines it, `fall` when they land on it. the others stay like the ones from `like`.

a name from `/playsound` only works with one of those, like `sound("break", "block.bell.use")`. alone it has to be a [name like `stone`](blocks.md#sounds).

[Bells.java](../examples/Bells.java) has a bell that rings with redstone, and a handbell with the same file but higher that calls animals.

## the file

- it has to be a real `.ogg`, renaming an mp3 doesn't work. [audacity](https://www.audacityteam.org) can save them
- save it as **mono**. stereo is equally loud everywhere, which is only good for music

if minecraft can't play a file, the log and the [error list](troubleshooting.md#where-to-look) say why. the rest of your mod still works.

save a new file while the game runs and it's used right away.

## subtitles

players who turned on subtitles read `Ding` when they hear `ding.ogg`. for a better text:

```java
game.subtitle("ding.ogg", "A bell rings");
game.subtitle("hum.ogg", "");
```

`""` is for sounds nobody needs to know about. a block's own sounds have minecraft's, like `Block broken`.

## who hears it

players need your mod to hear your own sounds. without it they can still join, it's just quiet. music only plays for players with daggry-loader or dagbric, also when it's one of minecraft's.
