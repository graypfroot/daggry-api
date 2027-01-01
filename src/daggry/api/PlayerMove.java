package daggry.api;

public interface PlayerMove {
    Player player();

    Place from();

    Place to();

    void cancel();
}
