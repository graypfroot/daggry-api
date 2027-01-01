import daggry.api.*;

@Mod("smasher")
class Smasher {
    void load(Game game) {
        Item hammer = game.item("hammer").like("iron_pickaxe").durability(1500).miningSpeed(4).damage(9).attackSpeed(0.8);
        hammer.onHit(e -> {
            Living target = e.target();
            target.push(0, 0.5, 0);
            for (Mob mob : target.world().mobs(target.place(), 3)) if (!mob.equals(target)) mob.hurt(4, e.player());
        });

        game.onBlockBreak(e -> {
            Player player = e.player();
            if (player.sneaking()) return;
            boolean floor = Math.abs(player.place().pitch()) > 50;
            boolean northSouth = Math.abs(Math.cos(Math.toRadians(player.place().yaw()))) > 0.7;
            for (int a = -1; a <= 1; a++) {
                for (int b = -1; b <= 1; b++) {
                    if (a == 0 && b == 0) continue;
                    Place next = floor ? e.place().move(a, 0, b) : northSouth ? e.place().move(a, b, 0) : e.place().move(0, b, a);
                    if (player.holding().is(hammer) && player.world().block(next).is(e.block())) player.mine(next);
                }
            }
        });

        Item scythe = game.item("scythe").like("iron_hoe").damage(7).attackSpeed(1);
        scythe.onHit(e -> {
            if (e.target() instanceof Mob mob && mob.is("zombie")) e.damage(e.damage() * 2);
            e.player().heal(e.damage() / 4);
        });

        game.craft(hammer).shape("iii", "isi", " s ").with('i', "iron_ingot").with('s', "stick");
        game.craft(scythe).shape("iii", "  s", " s ").with('i', "iron_ingot").with('s', "stick");
    }
}
