package daggry.api;

public interface PlayerClick {
    Player player();

    Player other();

    void cancel();
}
