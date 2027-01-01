package daggry.api;

public interface MobHit {
    Mob mob();

    Player player();

    double damage();

    void damage(double damage);

    void cancel();
}
