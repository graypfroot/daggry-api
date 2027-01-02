import daggry.api.*;

@Mod("bells")
class Bells {
    void load(Game game) {
        game.subtitle("ding.ogg", "A bell rings");

        CustomBlock bell = game.block("big_bell").like("bell").texture("big_bell_top.png", "big_bell.png", "big_bell_top.png").sound("ding.ogg");
        bell.onUse(e -> ring(e));
        bell.onPower(e -> {
            if (e.block().powered()) ring(e);
        });
        game.craft(bell).shape("sss", "sgs", "sis").with('s', "stick").with('g', "gold_block").with('i', "iron_ingot");

        Item handbell = game.item("handbell").stackSize(1);
        handbell.onUse(e -> {
            Place here = e.player().place();
            e.player().world().sound(here, "ding.ogg", 2, 1.5);
            for (Mob mob : e.player().world().mobs(here, 32)) {
                if (mob.is("cow") || mob.is("sheep") || mob.is("pig") || mob.is("chicken")) mob.walkTo(here, 1.2);
            }
            e.cooldown(2);
        });
        game.craft(handbell).shape("s", "g", "i").with('s', "stick").with('g', "gold_ingot").with('i', "iron_nugget");
    }

    void ring(BlockEvent e) {
        e.world().sound(e.place(), "ding.ogg", 4, 0.7);
    }
}
