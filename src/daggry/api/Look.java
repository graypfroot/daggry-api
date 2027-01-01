package daggry.api;

public interface Look {
    Place place();

    Place hit();

    Block block();

    Living living();

    Mob mob();

    Player player();
}
