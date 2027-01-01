package daggry.api;

public interface Packet extends Thing {
    Player player();

    boolean fromPlayer();

    Object raw();

    void cancel();
}
