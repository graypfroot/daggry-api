package daggry.api;

import java.util.List;

public interface Living {
    String name();

    World world();

    Place place();

    Place eyes();

    Look look(double distance);

    void teleport(Place place);

    boolean move(double x, double y, double z);

    void push(double x, double y, double z);

    double speed();

    boolean grounded();

    boolean fits(Place place);

    Place predict(double seconds);

    List<Player> seenBy();

    void hide();

    void show();

    boolean hidden();

    void hideFrom(Player player);

    void showTo(Player player);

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
