package daggry.api;

public interface PlayerHurt {
    Player player();

    Mob mob();

    Player by();

    String cause();

    double damage();

    void damage(double damage);

    void cancel();
}
