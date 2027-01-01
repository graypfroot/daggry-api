package daggry.api;

public interface ItemUse {
    Player player();

    void useUp(int count);

    default void useUp() {
        useUp(1);
    }
}
