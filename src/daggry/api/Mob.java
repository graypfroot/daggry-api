package daggry.api;

public interface Mob extends Living, Thing {
    void name(String name);

    void remove();

    boolean walkTo(Place place, double speed);

    default boolean walkTo(Place place) {
        return walkTo(place, 1);
    }
}
