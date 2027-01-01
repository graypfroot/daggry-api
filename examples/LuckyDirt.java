import daggry.api.*;

@Mod("lucky-dirt")
class LuckyDirt {
    void load(Game game) {
        game.onBlockBreak(e -> {
            if (!e.block().is("dirt") && !e.block().is("grass_block")) return;
            e.drop("diamond");
            e.player().tell("lucky!");
        });
    }
}
