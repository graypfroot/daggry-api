import daggry.api.*;

@Mod("boned")
class Boned {
    void load(Game game) {
        game.onMobKill(e -> {
            if (!e.mob().is("skeleton")) return;
            e.player().tell("You boned them.");
        });
    }
}
