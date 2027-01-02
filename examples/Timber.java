import daggry.api.*;
import java.util.ArrayList;
import java.util.List;

@Mod("timber")
class Timber {
    void load(Game game) {
        Setting most = game.setting("most_logs", 150).between(1, 300).about("how many logs fall at once");
        Setting axe = game.setting("only_with_axe", true);
        Setting when = game.setting("when", "standing").choices("standing", "sneaking", "always").about("what you have to do so the whole tree falls");

        game.onBlockBreak(e -> {
            Player player = e.player();
            Thing tool = player.holding();
            if (!e.block().is("#logs")) return;
            if (axe.yes() && !tool.id().endsWith("_axe")) return;
            if (!when.text().equals("always") && player.sneaking() != when.text().equals("sneaking")) return;

            List<Place> logs = new ArrayList<>(List.of(e.place()));
            boolean leaves = false;
            for (int i = 0; i < logs.size(); i++) {
                for (int x = -1; x <= 1; x++) for (int y = 0; y <= 1; y++) for (int z = -1; z <= 1; z++) {
                    Place next = logs.get(i).move(x, y, z);
                    PlacedBlock block = player.world().block(next);
                    if (block.is("#leaves")) leaves = true;
                    if (block.is(e.block()) && logs.size() < 300 && !logs.contains(next)) logs.add(next);
                }
            }
            if (!leaves) return;
            int count = Math.min(most.number(), logs.size());
            for (Place log : logs.subList(1, count)) if (player.holding().is(tool)) player.mine(log);
        });
    }
}
