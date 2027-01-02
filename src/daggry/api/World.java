package daggry.api;

import java.util.List;

public interface World {
    String name();

    PlacedBlock block(Place place);

    Look look(Place from, double distance);

    void set(Place place, String block);

    void mine(Place place);

    Mob spawn(String mob, Place place);

    void drop(Place place, String item, int count);

    void explode(Place place, double power, boolean breakBlocks);

    void sound(Place place, String sound, double volume, double pitch);

    void particles(Place place, String particle, int count);

    List<Player> players();

    List<Mob> mobs();

    List<Mob> mobs(Place near, double distance);

    int time();

    void time(int time);

    boolean raining();

    void rain(boolean rain);

    default void set(Place place, Thing block) {
        set(place, block.id());
    }

    default void drop(Place place, String item) {
        drop(place, item, 1);
    }

    default void drop(Place place, Thing item, int count) {
        drop(place, item.id(), count);
    }

    default void drop(Place place, Thing item) {
        drop(place, item.id(), 1);
    }

    default void explode(Place place, double power) {
        explode(place, power, true);
    }

    default void lightning(Place place) {
        spawn("lightning_bolt", place);
    }

    default void sound(Place place, String sound) {
        sound(place, sound, 1, 1);
    }
}
