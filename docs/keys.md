# keys

```java
game.key("wave", "h", e -> e.player().tell("you wave at nobody"));
```

| | |
|-|-|
| `"wave"` | the id, only `a-z`, `0-9` and `_` |
| `"h"` | the key it starts on |
| the rest | what happens |

the code runs on the server, so you can give, take and teleport right there. no [message](messages.md) needed.

it shows up in options, controls, key binds, under the name of your mod. players can change it there.

the name there is made from the id. set your own with `name`:

```java
game.key("open_bag", "b", e -> e.player().give("bread")).name("Grab a snack");
```

## key names

| keys | write |
|-|-|
| letters and numbers | `"h"`, `"5"` |
| function keys | `"f6"` |
| arrows | `"up"`, `"down"`, `"left"`, `"right"` |
| shift, control, alt | `"left shift"`, `"right control"`, `"left alt"` |
| number pad | `"keypad 1"`, `"keypad add"`, `"keypad enter"` |
| other | `"space"`, `"tab"`, `"enter"`, `"caps lock"`, `"insert"`, `"delete"`, `"home"`, `"end"`, `"page up"`, `"page down"` |
| signs | `"comma"`, `"period"`, `"minus"`, `"equal"`, `"slash"`, `"backslash"`, `"semicolon"`, `"apostrophe"`, `"grave accent"`, `"left bracket"`, `"right bracket"` |
| mouse | `"mouse middle"`, `"mouse 4"`, `"mouse 5"` |

signs are where they are on an american keyboard.

if the name doesn't exist, the log says so and the key starts out as not bound. the player can still pick one.

## good to know

- it doesn't run while a screen is open, like the chat or the inventory
- holding the key down runs it again and again
- if minecraft or another mod uses the same key, both happen. check the controls screen for a free one
- on a server it only works if [the server has the mod too](multiplayer.md#who-needs-what). otherwise the player gets a message about that
- everyone can press it. add `.cheats()` if it's only for people who can use cheats
- minecraft remembers keys in `options.txt`. if you change the key in your code later, people who already ran the mod keep the old one until they reset it in controls
- new keys need a restart
