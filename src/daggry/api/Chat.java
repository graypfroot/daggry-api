package daggry.api;

public interface Chat {
    Player player();

    String text();

    void cancel();
}
