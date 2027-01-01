package daggry.api;

import java.util.function.Consumer;

public interface Game {
    Item item(String id);

    CustomBlock block(String id);

    Recipe craft(String item, int count);

    void smelt(String from, String to);

    Command command(String words, Consumer<CommandUse> run);

    Key key(String id, String key, Consumer<KeyUse> run);

    void onStart(Runnable run);

    void onBlockBreak(Consumer<BlockBreak> run);

    Data data();

    void log(String text);

    default Recipe craft(String item) {
        return craft(item, 1);
    }

    default Recipe craft(Thing item, int count) {
        return craft(item.id(), count);
    }

    default Recipe craft(Thing item) {
        return craft(item.id(), 1);
    }

    default void smelt(Thing from, String to) {
        smelt(from.id(), to);
    }

    default void smelt(String from, Thing to) {
        smelt(from, to.id());
    }

    default void smelt(Thing from, Thing to) {
        smelt(from.id(), to.id());
    }
}
