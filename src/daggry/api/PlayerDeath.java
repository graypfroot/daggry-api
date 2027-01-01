package daggry.api;

public interface PlayerDeath {
    Player player();

    Mob mob();

    Player by();

    String cause();
}
