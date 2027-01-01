package daggry.api;

public interface ClientMessage extends Values {
    boolean yes(String name);

    Place place(String name);

    default boolean yes(String name, boolean otherwise) {
        return has(name) ? yes(name) : otherwise;
    }

    default Place place(String name, Place otherwise) {
        return has(name) ? place(name) : otherwise;
    }
}
