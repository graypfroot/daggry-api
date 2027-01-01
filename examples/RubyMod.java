import daggry.api.*;

@Mod("ruby")
class RubyMod {
    void load(Game game) {
        Item ruby = game.item("ruby").name("Ruby").stackSize(16);

        ruby.onUse(e -> {
            e.useUp();
            e.player().give("emerald", 3);
        });

        game.onBlockBreak(e -> {
            if (e.block().is("diamond_ore") || e.block().is("deepslate_diamond_ore")) e.drop(ruby);
        });

        CustomBlock block = game.block("ruby_block").name("Block of Ruby").like("diamond_block").light(7);

        block.onUse(e -> e.player().tell("shiny!"));

        game.craft(block).shape("rrr", "rrr", "rrr").with('r', ruby);
        game.craft(ruby, 9).from(block);

        game.craft(ruby, 2).from("diamond").from("redstone", 4);

        game.craft("diamond_pickaxe")
            .shape("rrr", " s ", " s ")
            .with('r', ruby)
            .with('s', "stick");

        game.smelt(ruby, "redstone");
    }
}
