import daggry.api.*;
import java.util.List;

@Mod("tag")
class TagMod {
    String it;

    void load(Game game) {
        Client client = game.client();
        client.onReceive("it <name>", m -> {
            boolean me = m.text("name").equals(client.name());
            client.title(me ? "you're it" : "", me ? "hit someone" : m.text("name") + " is it");
            client.sound(me ? "entity.ender_dragon.growl" : "block.note_block.pling");
        });

        game.command("playtag", e -> make(game, e.player()));
        game.command("playtag stop", e -> {
            it = null;
            game.tell("no more tag");
        });

        game.onPlayerHurt(e -> {
            if (it == null || e.by() == null) return;
            e.cancel();
            if (e.by().uuid().equals(it)) make(game, e.player());
        });

        game.onLeave(e -> {
            if (!e.player().uuid().equals(it)) return;
            it = null;
            List<Player> left = game.players();
            if (!left.isEmpty()) make(game, left.get((int) (Math.random() * left.size())));
        });
    }

    void make(Game game, Player player) {
        it = player.uuid();
        player.effect("speed", 10);
        for (Player other : game.players()) {
            if (other.canSend()) other.send("it", player);
            else other.tell(player.name() + " is it");
        }
    }
}
