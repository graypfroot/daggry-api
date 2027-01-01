# food and drinks

```java
import daggry.api.*;

@Mod("snacks")
class Snacks {
    void load(Game game) {
        Item pie = game.item("berry_pie").food(8);

        pie.onEat(e -> e.player().effect("regeneration", 10));

        game.craft(pie).from("wheat", 2).from("sweet_berries", 3).from("egg").from("sugar");
    }
}
```

`food(8)` fills four drumsticks. `onEat` runs when it's finished.

## settings

| method | what it does | if you leave it out |
|-|-|-|
| `food(8)` | hunger, 0 to 20. one drumstick is 2 | |
| `food(8, 12.8)` | with saturation, which decides how long you stay full | 1.2 for every hunger, same as bread |
| `drink()` | you drink it instead | |
| `alwaysEat()` | also when you're not hungry, like a golden apple | only when hungry |
| `eatTime(0.8)` | seconds it takes | 1.6 |
| `leftover("bowl")` | what you get back | |

minecraft's own, to compare:

| food | hunger | saturation |
|-|-|-|
| cookie | 2 | 0.4 |
| apple | 4 | 2.4 |
| bread | 5 | 6 |
| golden carrot | 6 | 14.4 |
| steak | 8 | 12.8 |

you can also start from one: `like("cooked_beef")`, `like("golden_apple")`. that copies its effects too. see [like](items.md#like).

## drinks

```java
Item soda = game.item("glow_soda").drink().eatTime(0.8).leftover("glass_bottle");

soda.onEat(e -> {
    e.cooldown(5);
    e.player().effect("speed", 60, 2);
});
```

a drink without `food` doesn't fill anything and you can always drink it. it's still `onEat`.

`onEat` gives you the same things as [onUse](items.md#right-click). `onUse` on food runs when you start eating. you don't need `useUp`, eating already takes one away.

## cooking

```java
Item raw = game.item("raw_pie");
Item pie = game.item("pie").food(8);

game.cook(raw, pie);
```

works in a furnace, a smoker and on a campfire. [more here](recipes.md#cooking).
