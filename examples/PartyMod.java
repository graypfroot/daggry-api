import daggry.api.*;

@Mod("party")
class PartyMod {
    void load(Game game) {
        game.command("roll [sides:2-1000]", e -> {
            int sides = e.number("sides", 6);
            e.tell("you rolled " + (1 + (int) (Math.random() * sides)));
        });

        game.command("gift <who:player> <what:item> [count:1-64]", e -> {
            Player who = e.player("who");
            who.give(e.text("what"), e.number("count", 1));
            who.tell("you got a gift!");
        }).cheats();

        game.key("wave", "h", e -> e.player().tell("you wave at nobody"));
    }
}
