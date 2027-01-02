import daggry.api.*;

@Mod("mana")
class Mana {
    Item wand;

    void load(Game game) {
        wand = game.item("wand").stackSize(1).lore("sneak and right click to pick a spell");
        game.craft(wand).shape("  a", " s ", "s  ").with('a', "amethyst_shard").with('s', "stick");

        wand.onUse(e -> {
            Player player = e.player();
            String spell = player.data().text("spell", "fire");
            if (player.sneaking()) {
                player.open(game.window("Pick a spell")
                    .choice("spell", spell, "fire", "ice", "heal")
                    .button("Done", w -> player.data().set("spell", w.text("spell"))));
            } else if (mana(player) >= 5) {
                setMana(player, mana(player) - 5);
                cast(player, spell);
            }
        });

        game.every(0.5, () -> {
            for (Player player : game.players()) setMana(player, Math.min(20, mana(player) + 1));
        });
    }

    int mana(Player player) {
        return player.data().number("mana", 20);
    }

    void setMana(Player player, int mana) {
        player.data().set("mana", mana);
        if (player.holding().is(wand)) player.draw("hotbar", mana / 20.0, "blue");
        else player.draw("hotbar", "");
    }

    void cast(Player player, String spell) {
        if (spell.equals("heal")) {
            player.heal(4);
            return;
        }

        Look look = player.look(20);
        Place eyes = player.eyes();
        for (int i = 2; i < eyes.distance(look.hit()); i++) player.world().particles(eyes.ahead(i), spell.equals("fire") ? "flame" : "snowflake", 2);

        if (look.mob() == null) return;
        look.mob().hurt(4, player);
        if (spell.equals("fire")) look.mob().burn(5);
        else look.mob().effect("slowness", 5, 4);
    }
}
