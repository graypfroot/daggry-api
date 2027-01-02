package daggry.api;

public interface Thing {
    String id();

    default boolean is(String id) {
        return id.startsWith("#") ? Group.has.test(id, id()) : id().equals(id.contains(":") ? id : "minecraft:" + id);
    }

    default boolean is(Thing thing) {
        return id().equals(thing.id());
    }
}
