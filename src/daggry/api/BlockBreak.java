package daggry.api;

public interface BlockBreak extends BlockEvent {
    Player player();

    void cancel();

    void drop(String item, int count);

    default void drop(String item) {
        drop(item, 1);
    }

    default void drop(Thing item, int count) {
        drop(item.id(), count);
    }

    default void drop(Thing item) {
        drop(item.id(), 1);
    }
}
