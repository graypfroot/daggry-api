package daggry.api;

public interface Player extends Living {
    String uuid();

    boolean online();

    boolean canCheat();

    void kick(String why);

    boolean canSend();

    void send(String message, Object... values);

    int ping();

    Place saw(Living other);

    void tell(String text);

    void hint(String text);

    void title(String big, String small);

    void sound(String sound);

    void give(String item, int count);

    int count(String item);

    boolean take(String item, int count);

    Thing holding();

    boolean wearing(String item);

    boolean mine(Place place);

    int food();

    void food(int food);

    int levels();

    void giveXp(int points);

    String mode();

    void mode(String mode);

    boolean sneaking();

    boolean sprinting();

    Data data();

    default void title(String text) {
        title(text, "");
    }

    default void give(String item) {
        give(item, 1);
    }

    default void give(Thing item, int count) {
        give(item.id(), count);
    }

    default void give(Thing item) {
        give(item.id(), 1);
    }

    default int count(Thing item) {
        return count(item.id());
    }

    default boolean wearing(Thing item) {
        return wearing(item.id());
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
