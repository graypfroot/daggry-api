package daggry.api;

public interface ItemHit {
    Player player();

    Living target();

    double damage();

    void damage(double damage);

    void cancel();
}
