package daggry.api;

public interface Slots {
    int size();

    Slots at(char letter);

    Slots at(int slot);

    Thing item();

    int count();

    int count(String item);

    boolean give(String item, int count);

    boolean take(String item, int count);

    void clear();

    default int count(Thing item) {
        return count(item.id());
    }

    default boolean give(String item) {
        return give(item, 1);
    }

    default boolean give(Thing item, int count) {
        return give(item.id(), count);
    }

    default boolean give(Thing item) {
        return give(item.id(), 1);
    }

    default boolean take(String item) {
        return take(item, 1);
    }

    default boolean take(Thing item, int count) {
        return take(item.id(), count);
    }

    default boolean take(Thing item) {
        return take(item.id(), 1);
    }
}
