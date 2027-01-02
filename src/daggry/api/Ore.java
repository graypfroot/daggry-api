package daggry.api;

public interface Ore {
    Ore like(String ore);

    Ore size(int blocks);

    Ore perChunk(double veins);

    Ore height(int lowest, int highest);

    Ore height(int lowest, int highest, int most);

    Ore in(String... where);

    Ore deepslate(String block);

    Ore replaces(String... blocks);

    default Ore deepslate(Block block) {
        return deepslate(block.id());
    }

    default Ore replaces(Block block) {
        return replaces(block.id());
    }
}
