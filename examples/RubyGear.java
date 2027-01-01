import daggry.api.*;

@Mod("rubygear")
class RubyGear {
    Game game;
    Item ruby;

    void load(Game game) {
        this.game = game;
        ruby = game.item("ruby");

        Item sword = tool("sword", 8, "r", "r", "s");
        tool("pickaxe", 6, "rrr", " s ", " s ").miningSpeed(10);
        tool("axe", 10, "rr", "rs", " s").miningSpeed(10);
        tool("shovel", 6, "r", "s", "s").miningSpeed(10);
        tool("hoe", 2, "rr", " s", " s").miningSpeed(10);

        Item helmet = armor("helmet", 4, "rrr", "r r");
        Item chestplate = armor("chestplate", 9, "r r", "rrr", "rrr");
        Item leggings = armor("leggings", 7, "rrr", "r r", "r r").wornTexture("ruby_armor_legs.png");
        Item boots = armor("boots", 4, "r r", "r r");

        game.smith(sword).from("diamond_sword").from(ruby);

        game.every(1, () -> {
            for (Player player : game.players()) {
                if (player.wearing(helmet) && player.wearing(chestplate) && player.wearing(leggings) && player.wearing(boots))
                    player.effect("fire_resistance", 2);
            }
        });
    }

    Item tool(String kind, double damage, String... shape) {
        Item tool = game.item("ruby_" + kind).like("diamond_" + kind).durability(2000).repairWith(ruby).enchanting(18).damage(damage);
        game.craft(tool).shape(shape).with('r', ruby).with('s', "stick");
        return tool;
    }

    Item armor(String piece, int points, String... shape) {
        Item armor = game.item("ruby_" + piece).like("diamond_" + piece).armor(points).repairWith(ruby).enchanting(18).wornTexture("ruby_armor.png");
        game.craft(armor).shape(shape).with('r', ruby);
        return armor;
    }
}
