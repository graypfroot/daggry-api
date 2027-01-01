package daggry.api;

public interface Living {
    String name();

    World world();

    Place place();

    void teleport(Place place);

    void push(double x, double y, double z);

    double health();

    void health(double health);

    double maxHealth();

    void heal(double health);

    void hurt(double damage);

    void hurt(double damage, Player by);

    void kill();

    void burn(int seconds);

    void effect(String effect, int seconds, int level);

    void clearEffects();

    default void effect(String effect, int seconds) {
        effect(effect, seconds, 1);
    }
}
