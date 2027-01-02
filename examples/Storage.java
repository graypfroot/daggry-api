import daggry.api.*;

@Mod("storage")
class Storage {
    void load(Game game) {
        CustomBlock crate = game.block("crate").like("oak_planks").slots(54);
        game.craft(crate).shape("ppp", "c c", "ppp").with('p', "#planks").with('c', "chest");

        Item backpack = game.item("backpack").stackSize(1);
        backpack.onUse(e -> e.player().open("Backpack", e.player().slots("backpack", 27)));
        game.craft(backpack).shape("lll", "lcl", "lll").with('l', "leather").with('c', "chest");

        Menu inside = game.menu("Dryer", "i > o")
            .slot('i', "rotten_flesh")
            .item('>', "arrow", "5 seconds each")
            .output('o');

        CustomBlock dryer = game.block("dryer")
            .like("furnace")
            .texture("dryer_top.png", "dryer_side.png", "dryer_top.png")
            .front("dryer_front.png")
            .states("off", "on")
            .light("on", 8)
            .slots(inside);

        dryer.every(5, e -> {
            Slots in = e.block().slots().at('i'), out = e.block().slots().at('o');
            if (in.count() > 0 && out.give("leather")) in.take("rotten_flesh");
            e.block().state(in.count() > 0 ? "on" : "off");
        });

        game.craft(dryer).shape("ccc", "cfc", "ccc").with('c', "cobblestone").with('f', "campfire");
    }
}
