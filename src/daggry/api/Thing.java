package daggry.api;

public interface Thing {
    String id();

    default boolean is(String id) {
        return id().equals(id.contains(":") ? id : "minecraft:" + id);
    }

    default boolean is(Thing thing) {
        return id().equals(thing.id());
    }
}
