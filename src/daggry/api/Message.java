package daggry.api;

public interface Message extends Values {
    Player player();

    Player player(String name);

    boolean yes(String name);

    Place place(String name);

    default Player player(String name, Player otherwise) {
        return has(name) ? player(name) : otherwise;
    }

    default boolean yes(String name, boolean otherwise) {
        return has(name) ? yes(name) : otherwise;
    }

    default Place place(String name, Place otherwise) {
        return has(name) ? place(name) : otherwise;
    }
}
