package daggry.api;

public record Place(String world, double x, double y, double z, float yaw, float pitch) {
    public Place(String world, double x, double y, double z) {
        this(world, x, y, z, 0, 0);
    }

    public Place move(double x, double y, double z) {
        return new Place(world, this.x + x, this.y + y, this.z + z, yaw, pitch);
    }
}
