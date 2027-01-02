import daggry.api.*;

@Mod("crusher")
class Crusher {
    void load(Game game) {
        CustomBlock crusher = game.block("crusher")
            .like("furnace")
            .texture("crusher_top.png", "crusher_side.png", "crusher_top.png")
            .front("crusher_front.png")
            .states("off", "on")
            .light("on", 8);

        crusher.onUse(e -> {
            Data data = e.block().data();
            if (e.player().take("cobblestone")) {
                data.set("stones", data.number("stones", 0) + 1);
                e.block().state("on");
            }
            e.player().hint(data.number("stones", 0) + " stones inside");
        });

        crusher.every(2, e -> {
            Data data = e.block().data();
            int left = data.number("stones", 0);
            if (left == 0) return;
            data.set("stones", left - 1);
            if (left == 1) e.block().state("off");
            e.world().drop(e.place().ahead(1), "gravel");
            e.world().sound(e.place(), "block.gravel.break");
        });

        crusher.onRemove(e -> e.world().drop(e.place(), "cobblestone", e.block().data().number("stones", 0)));

        game.craft(crusher).shape("ccc", "cpc", "crc").with('c', "cobblestone").with('p', "piston").with('r', "redstone");
    }
}
