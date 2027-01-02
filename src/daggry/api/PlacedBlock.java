package daggry.api;

public interface PlacedBlock extends Block {
    String state();

    void state(String state);

    boolean powered();

    Data data();

    Slots slots();
}
