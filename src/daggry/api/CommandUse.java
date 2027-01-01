package daggry.api;

public interface CommandUse {
    Player player();

    void tell(String text);

    boolean has(String name);

    String text(String name);

    int number(String name);

    double decimal(String name);

    Player player(String name);

    default String text(String name, String otherwise) {
        return has(name) ? text(name) : otherwise;
    }

    default int number(String name, int otherwise) {
        return has(name) ? number(name) : otherwise;
    }

    default double decimal(String name, double otherwise) {
        return has(name) ? decimal(name) : otherwise;
    }

    default Player player(String name, Player otherwise) {
        return has(name) ? player(name) : otherwise;
    }
}
