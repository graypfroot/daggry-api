package daggry.api;

public interface Plant {
    Plant size(int plants);

    Plant perChunk(double patches);

    Plant height(int lowest, int highest);

    Plant in(String... where);
}
