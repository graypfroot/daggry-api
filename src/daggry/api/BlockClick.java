package daggry.api;

public interface BlockClick {
    Block block();

    Player player();

    Place place();

    void cancel();
}
