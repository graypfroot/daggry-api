package daggry.api;

import java.util.List;
import java.util.function.Consumer;

public interface Game {
    Item item(String id);

    CustomBlock block(String id);

    Ore ore(String block);

    Plant plant(String block);

    Menu menu(String title, String... rows);

    Window window(String title);

    Setting setting(String name, boolean normal);

    Setting setting(String name, int normal);

    Setting setting(String name, double normal);

    Setting setting(String name, String normal);

    Recipe craft(String item, int count);

    void smelt(String from, String to);

    void cook(String from, String to);

    Recipe cut(String item, int count);

    Recipe smith(String item);

    Command command(String words, Consumer<CommandUse> run);

    Key key(String id, String key, Consumer<KeyUse> run);

    void subtitle(String sound, String text);

    Client client();

    void onReceive(String message, Consumer<Message> run);

    void onPacket(String name, Consumer<Packet> run);

    void onStart(Runnable run);

    void onOpen(Runnable run);

    void onClose(Runnable run);

    void onBlockBreak(Consumer<BlockBreak> run);

    void onBlockPlace(Consumer<BlockPlace> run);

    void onBlockClick(Consumer<BlockClick> run);

    void onMobKill(Consumer<MobKill> run);

    void onMobDeath(Consumer<MobDeath> run);

    void onMobHit(Consumer<MobHit> run);

    void onMobClick(Consumer<MobClick> run);

    void onPlayerClick(Consumer<PlayerClick> run);

    void onPlayerMove(Consumer<PlayerMove> run);

    void onPlayerHurt(Consumer<PlayerHurt> run);

    void onPlayerDeath(Consumer<PlayerDeath> run);

    void onJoin(Consumer<PlayerEvent> run);

    void onLeave(Consumer<PlayerEvent> run);

    void onRespawn(Consumer<PlayerEvent> run);

    void onChat(Consumer<Chat> run);

    void onTick(Runnable run);

    Task after(double seconds, Runnable run);

    Task every(double seconds, Runnable run);

    World world(String name);

    List<Player> players();

    Player player(String nameOrUuid);

    void tell(String text);

    void send(String message, Object... values);

    void run(String command);

    Data data();

    Data data(String uuid);

    Slots slots(String name, int size);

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

    default void cook(Thing from, String to) {
        cook(from.id(), to);
    }

    default void cook(String from, Thing to) {
        cook(from, to.id());
    }

    default void cook(Thing from, Thing to) {
        cook(from.id(), to.id());
    }

    default Recipe cut(String item) {
        return cut(item, 1);
    }

    default Recipe cut(Thing item, int count) {
        return cut(item.id(), count);
    }

    default Recipe cut(Thing item) {
        return cut(item.id(), 1);
    }

    default Recipe smith(Thing item) {
        return smith(item.id());
    }

    default Ore ore(Block block) {
        return ore(block.id());
    }

    default Plant plant(Block block) {
        return plant(block.id());
    }
}
