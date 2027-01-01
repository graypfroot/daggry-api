package daggry.api;

public interface ItemUse {
    Player player();

    void useUp(int count);

    void cooldown(double seconds);

    default void useUp() {
        useUp(1);
    }
}
