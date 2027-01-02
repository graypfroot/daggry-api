package daggry.api;

public interface Look {
    Place place();

    Place hit();

    PlacedBlock block();

    Living living();

    Mob mob();

    Player player();
}
