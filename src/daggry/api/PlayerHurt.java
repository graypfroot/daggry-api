package daggry.api;

public interface PlayerHurt {
    Player player();

    Mob mob();

    String cause();

    double damage();

    void damage(double damage);

    void cancel();
}
