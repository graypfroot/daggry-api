package daggry.api;

public interface PlayerDeath {
    Player player();

    Mob mob();

    String cause();
}
