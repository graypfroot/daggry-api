import daggry.api.*;

@Mod("shop")
class Shop {
    void load(Game game) {
        Menu colors = game.menu("Colors");
        for (String kind : new String[] {"wool", "carpet", "concrete", "terracotta", "stained_glass", "candle", "banner"}) {
            for (String color : new String[] {"white", "black", "red", "orange", "yellow", "lime", "light_blue", "purple", "pink"}) buy(colors, color + "_" + kind, 16, 1);
        }

        Menu sell = game.menu("Sell");
        sell(sell, "wheat", 20);
        sell(sell, "carrot", 22);
        sell(sell, "potato", 26);
        sell(sell, "rotten_flesh", 32);
        sell(sell, "coal", 15);
        sell(sell, "iron_ingot", 4);

        Menu shop = game.menu("Shop",
            "  c s h  ",
            "        x");
        shop.button('c', "pink_wool", "Colors", e -> e.player().open(colors));
        shop.button('s', "wheat", "Sell", e -> e.player().open(sell));
        shop.button('h', "golden_apple", "Heal\n3 emeralds", e -> {
            if (e.player().take("emerald", 3)) e.player().heal(20);
            else no(e.player());
        });
        shop.button('x', "barrier", "Close", e -> e.player().close());

        game.command("shop", e -> e.player().open(shop));
    }

    void buy(Menu menu, String item, int count, int price) {
        menu.button(item, count + " " + item.replace('_', ' ') + "\n" + price + " emerald", e -> {
            if (e.player().take("emerald", price)) e.player().give(item, count);
            else no(e.player());
        });
    }

    void sell(Menu menu, String item, int count) {
        menu.button(item, count + " " + item.replace('_', ' ') + "\nfor 1 emerald\nshift click sells all", e -> {
            int times = e.shift() ? e.player().count(item) / count : 1;
            if (times > 0 && e.player().take(item, times * count)) e.player().give("emerald", times);
            else no(e.player());
        });
    }

    void no(Player player) {
        player.sound("entity.villager.no");
    }
}
