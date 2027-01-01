package daggry.api;

public interface Player {
    String name();

    void tell(String text);

    void give(String item, int count);

    Place place();

    void teleport(Place place);

    Data data();

    default void give(String item) {
        give(item, 1);
    }

    default void give(Thing item, int count) {
        give(item.id(), count);
    }

    default void give(Thing item) {
        give(item.id(), 1);
    }
}
