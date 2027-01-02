import daggry.api.*;

@Mod("garden")
class Garden {
    void load(Game game) {
        CustomBlock tulip = game.block("blue_tulip").shape("plant");
        game.craft("blue_dye").from(tulip);

        game.block("cattail").shape("tall_plant").growsOn("sand", "dirt", "grass_block", "mud");

        Item tomato = game.item("tomato").food(3);
        CustomBlock seeds = game.block("tomato_seeds").shape("crop").drops(tomato, 2);
        game.craft(seeds).from(tomato);

        Item berry = game.item("gold_berry").food(2).alwaysEat();
        CustomBlock bush = game.block("gold_bush").shape("plant").states("empty", "ripe").light("ripe", 6);
        bush.every(30, e -> {
            if (Math.random() < 0.2) e.block().state("ripe");
        });
        bush.onUse(e -> {
            if (!e.block().state().equals("ripe")) return;
            e.block().state("empty");
            e.player().give(berry, 2);
        });
        bush.onStep(0.5, e -> e.living().hurt(1));
    }
}
