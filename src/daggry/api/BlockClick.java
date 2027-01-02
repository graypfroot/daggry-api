package daggry.api;

public interface BlockClick extends BlockEvent {
    Player player();

    void cancel();
}
