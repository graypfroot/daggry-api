# ores and plants in the world

```java
import daggry.api.*;

@Mod("gems")
class Gems {
    void load(Game game) {
        Item ruby = game.item("ruby");
        CustomBlock ore = game.block("ruby_ore").like("diamond_ore").drops(ruby);

        game.ore(ore).like("diamond_ore");
    }
}
```

rubies are now as common as diamonds, in the same places. pictures: `mods/gems/ruby.png` and `mods/gems/ruby_ore.png`. without the second one it looks like diamond ore.

`game.block` makes the block, `game.ore` puts it in the ground. minecraft's blocks work too, `game.ore("gold_block")`.

**ores only show up in new chunks.** a chunk is a piece of the world, 16x16 blocks, and it gets its ores when somebody comes close for the first time. so go where nobody has been yet, or make a new world. a normal superflat world has none at all, not even minecraft's.

to see them right away, make a new world in creative, type `/gamemode spectator` and fly down to about -50. f3 shows how deep you are.

## like

| like | where |
|-|-|
| `coal_ore` | 0 and up, most at 96 |
| `copper_ore` | -16 to 112, most at 48 |
| `iron_ore` | -64 and up, most at 16 and 232 |
| `gold_ore` | -64 to 32, most at -16 |
| `redstone_ore` | -64 to 15, most at the bottom |
| `lapis_ore` | -64 to 64, most at 0 |
| `diamond_ore` | -64 to 16, most at the bottom |
| `emerald_ore` | -16 and up, only in mountains |
| `nether_quartz_ore`, `nether_gold_ore` | 10 to 117 in the nether |
| `ancient_debris` | 8 to 119 in the nether, most at 16, never next to air |

anything you set yourself wins over `like`, no matter which one comes first. `like("diamond_ore").perChunk(15)` is about twice as many diamonds.

the big copper and iron veins aren't copied, and neither is the extra gold in badlands or the extra quartz in basalt deltas.

## deepslate

below 0 the stone is deepslate, and an ore with a stone picture looks wrong in there. so make two blocks:

```java
Item ruby = game.item("ruby");
CustomBlock ore = game.block("ruby_ore").like("diamond_ore").drops(ruby);
CustomBlock deep = game.block("deepslate_ruby_ore").like("deepslate_diamond_ore").drops(ruby);

game.ore(ore).deepslate(deep).like("diamond_ore");
```

## settings

| method | what it does | if you leave it out |
|-|-|-|
| `size(6)` | about how many blocks are in one vein, 1 to 600 | 6 |
| `perChunk(4)` | how many veins in a chunk, 0 to 256. 0.1 is one in every tenth chunk | 8 |
| `height(-60, 20)` | from where to where, -2048 to 2047. the overworld only has -64 to 319 | the bottom to 64 |
| `height(-60, 20, -40)` | the same with most of them at -40 | |
| `in("desert")` | [where](#where) | the overworld |
| `deepslate(deep)` | the block to use in deepslate | the same block |
| `replaces("dirt")` | what it can replace, [groups](recipes.md#any-kind-of-planks) like `#sand` work too | the stone of every world |

"if you leave it out" is without `like`.

call `game.ore` again with the same block for a second kind of vein:

```java
CustomBlock marble = game.block("marble");

game.ore(marble).size(300).perChunk(0.5).height(0, 80);
game.ore(marble).size(600).perChunk(1).height(60, 200, 100).in("#is_mountain");
```

`replaces` can be anything in the ground:

```java
game.ore("clay").replaces("dirt").size(20).perChunk(4).height(50, 70);
```

`deepslate` and `replaces` don't go together, use `game.ore` twice for that. ores never go into villages, bastions and other buildings.

## where

`in` takes as many as you want:

- a biome, `"desert"`. f3 shows the name
- a group, `"#is_forest"`
- a world, `"overworld"`, `"the_nether"` or `"the_end"`

these groups exist: `#is_ocean` `#is_deep_ocean` `#is_river` `#is_beach` `#is_badlands` `#is_forest` `#is_jungle` `#is_taiga` `#is_savanna` `#is_mountain` `#is_hill`. there's none for deserts, plains, swamps or snow, so write the biomes.

a name that doesn't exist gets a line in the log when the world opens, the others still count. that way a biome that's only in 26.4.1 doesn't break anything on 1.20.1.

## what comes out

that's up to the block:

```java
Item ruby = game.item("ruby");
CustomBlock ore = game.block("ruby_ore").like("diamond_ore").drops(ruby, 1, 2).fortune().silkTouch().xp(3, 7);

game.ore(ore).like("diamond_ore");
game.smelt(ore, ruby);
```

| method | |
|-|-|
| `drops(ruby)`, `drops(ruby, 2)` | what it drops |
| `drops(ruby, 2, 5)` | 2 to 5 of them, 99 at most. `drops(ruby, 0, 1)` is sometimes nothing |
| `fortune()` | more of them with fortune, like diamonds |
| `silkTouch()` | the ore itself with silk touch |
| `xp(5)`, `xp(3, 7)` | xp, but not with silk touch |

`like` doesn't copy any of these. diamonds give 3 to 7 xp, coal 0 to 2.

use `xp` together with `drops`. a block that drops itself can be placed and mined again, and gives xp every time.

## plants

```java
CustomBlock bloom = game.block("desert_bloom").shape("plant").growsOn("sand");

game.plant(bloom).in("desert").size(6).perChunk(0.5);
```

| method | what it does | if you leave it out |
|-|-|-|
| `size(6)` | about how many stand together, 1 to 64 | 8 |
| `perChunk(0.5)` | how many of these groups in a chunk, 0 to 256 | 0.25 |
| `in("desert")` | [where](#where) | the overworld |
| `height(-50, 30)` | on floors between these heights, also in caves | on the surface |

works for the shapes `plant`, `tall_plant`, `pillar` and `cube`, and for minecraft's own like `game.plant("poppy")`.

**a plant only grows where it can stand.** without `growsOn("sand")` nothing shows up in a desert. see [plants](shapes.md#plants).

bone meal doesn't make them. crops and trees don't work.

[Topaz.java](../examples/Topaz.java) has all of this in one: an ore in stone, deepslate and the nether, more of it under deserts, and a desert flower.

## changing it later

numbers change right away, for chunks that are made from then on. what's already in the world stays.
