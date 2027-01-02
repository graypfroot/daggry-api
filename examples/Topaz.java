import daggry.api.*;

@Mod("topaz")
class Topaz {
    void load(Game game) {
        Item topaz = game.item("topaz");
        CustomBlock ore = ore(game, "topaz_ore", "diamond_ore", topaz);
        CustomBlock deep = ore(game, "deepslate_topaz_ore", "deepslate_diamond_ore", topaz);
        CustomBlock nether = ore(game, "nether_topaz_ore", "nether_gold_ore", topaz);

        game.ore(ore).deepslate(deep).like("diamond_ore");
        game.ore(ore).deepslate(deep).size(8).perChunk(6).height(0, 80).in("desert");
        game.ore(nether).size(5).perChunk(6).height(10, 117).in("the_nether");

        CustomBlock bloom = game.block("desert_bloom").shape("plant").growsOn("sand");
        game.plant(bloom).size(6).perChunk(0.5).in("desert");
        game.craft("orange_dye", 2).from(bloom);

        CustomBlock lamp = game.block("topaz_lamp").like("glowstone");
        game.craft(lamp, 4).shape(" t ", "tot", " t ").with('t', topaz).with('o', "torch");
    }

    CustomBlock ore(Game game, String name, String like, Item topaz) {
        CustomBlock ore = game.block(name).like(like).drops(topaz).silkTouch().fortune().xp(3, 7);
        game.smelt(ore, topaz);
        return ore;
    }
}
