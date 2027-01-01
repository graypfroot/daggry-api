package daggry.api;

public interface CommandUse extends Values {
    Player player();

    void tell(String text);

    Player player(String name);

    default Player player(String name, Player otherwise) {
        return has(name) ? player(name) : otherwise;
    }
}
