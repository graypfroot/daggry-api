package daggry.api;

public interface BlockEvent {
    PlacedBlock block();

    Place place();

    World world();
}
