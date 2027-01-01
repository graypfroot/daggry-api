import daggry.api.*;

@Mod("home")
class HomeMod {
    void load(Game game) {
        game.command("sethome [name]", e -> {
            String name = e.text("name", "home");
            e.player().data().set(name, e.player().place());
            e.tell("saved " + name);
        });

        game.command("home [name]", e -> {
            String name = e.text("name", "home");
            Place home = e.player().data().place(name, null);
            if (home == null) e.tell("you have no " + name + " yet, use /sethome");
            else e.player().teleport(home);
        });

        game.command("homes", e -> e.tell(String.join(", ", e.player().data().names())));
    }
}
